package com.wooya.mobile.room.blindbox;

import com.wooya.mobile.R;

import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.ImageView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment;
import com.wooya.mobile.room.blindbox.adapter.BlindBoxRecordItemAdapter;
import defpackage.r46;
import java.util.List;
import kotlin.Metadata;

@ev2(BlindBoxPresenter.class)
public final class BlindBoxRecordDialog extends BaseMvpListStatusDialogFragment<BlindBoxRecordItemAdapter, r46, BlindBoxPresenter> implements r46 {
    public final BlindBoxRecordItemAdapter f = new BlindBoxRecordItemAdapter();

    @Override // com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public final BaseQuickAdapter W6() {
        return this.f;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public final void X6() {
        BlindBoxPresenter mvpPresenter = getMvpPresenter();
        if (mvpPresenter != null) {
            mvpPresenter.b(this.e);
        }
    }

    @Override // defpackage.r46
    public final void Z5(List list) {
        S6(getResources().getString(R.string.blindbox_list_empty), R.mipmap.icon_blind_box_list_empty, list);
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public final void c7() {
        BlindBoxPresenter mvpPresenter = getMvpPresenter();
        if (mvpPresenter != null) {
            mvpPresenter.b(this.e);
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public final void d7() {
        BlindBoxPresenter mvpPresenter = getMvpPresenter();
        if (mvpPresenter != null) {
            mvpPresenter.b(this.e);
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        ImageView imageViewFindViewById = view.findViewById(R.id.bg);
        imageViewFindViewById.getClass();
        ImageView imageView = imageViewFindViewById;
        coil3.a aVarA = lyb.a(imageView.getContext());
        ba6 ba6Var = new ba6(imageView.getContext());
        ba6Var.c = R.mipmap.icon_dialog_blind_box_bg;
        ia6.g(ba6Var, imageView);
        nh7 viewLifecycleOwner = getViewLifecycleOwner();
        ba6Var.b().a(ia6.e, viewLifecycleOwner != null ? viewLifecycleOwner.getLifecycle() : null);
        aVarA.a(ba6Var.a());
        setCancelable(true);
        view.findViewById(R.id.bt_back).setOnClickListener(new View.OnClickListener() { // from class: d61
            public final void onClick(View view2) {
                this.a.dismiss();
            }
        });
        CommonViewExtKt.setGone(view.findViewById(R.id.bt_help));
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment, com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final int setContentLayout() {
        return R.layout.dialog_blind_box_record;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final boolean setOnTouchOutSideCancel() {
        return true;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final void setWindowLayout(Window window) {
        if (window != null) {
            window.setLayout(-1, -2);
        }
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
        if (window != null) {
            window.setWindowAnimations(R.style.WindowBottomAnimationStyle);
        }
        if (window != null) {
            window.setGravity(80);
        }
    }
}