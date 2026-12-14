package com.wooya.mobile.room.blindbox;

import com.wooya.mobile.R;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import com.wooya.mobile.base.fragment.BaseMvpDialogFragment;
import defpackage.jua;
import defpackage.r46;
import kotlin.Metadata;

@ev2(BlindBoxPresenter.class)
public final class BlindBoxRuleDialog extends BaseMvpDialogFragment<r46, BlindBoxPresenter> implements r46 {
    @Override // com.wooya.mobile.base.fragment.BaseMvpDialogFragment
    public final int getRootLayoutId() {
        return R.layout.dialog_blind_box_rule;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpDialogFragment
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
        view.findViewById(R.id.bt_back).setOnClickListener(new View.OnClickListener() { // from class: g61
            public final void onClick(View view2) {
                this.a.dismiss();
            }
        });
        view.findViewById(R.id.bt_help).setOnClickListener(new jua());
    }
}