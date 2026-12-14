package com.wooya.mobile.room.dialog;

import com.wooya.mobile.R;

import android.animation.AnimatorSet;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import com.tongdaxing.xchat_core.BaseMvpPresenter;
import com.tongdaxing.xchat_core.view.OnlineImageView;
import com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment;
import defpackage.b9d;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;

@ev2(BaseMvpPresenter.class)
public final class UserLevelUpdateDialog extends BaseMvpStatusDialogFragment<h66, BaseMvpPresenter<h66>> implements h66 {
    public View a;
    public View b;
    public View c;
    public final int[] d = {R.string.ic_room_cf_up1, R.string.ic_room_cf_up2, R.string.ic_room_cf_up3, R.string.ic_room_cf_up4, R.string.ic_room_cf_up5, R.string.ic_room_cf_up6, R.string.ic_room_cf_up7, R.string.ic_room_cf_up8, R.string.ic_room_cf_up9, R.string.ic_room_cf_up10, R.string.ic_room_cf_up11, R.string.ic_room_cf_up11, R.string.ic_room_cf_up12, R.string.ic_room_cf_up12, R.string.ic_room_cf_up13, R.string.ic_room_cf_up13, R.string.ic_room_cf_up14, R.string.ic_room_cf_up14, R.string.ic_room_cf_up15, R.string.ic_room_cf_up15};
    public final int[] e = {R.string.ic_room_ml_up1, R.string.ic_room_ml_up2, R.string.ic_room_ml_up3, R.string.ic_room_ml_up4, R.string.ic_room_ml_up5, R.string.ic_room_ml_up6, R.string.ic_room_ml_up7, R.string.ic_room_ml_up8, R.string.ic_room_ml_up9, R.string.ic_room_ml_up10};
    public final ta7 f = kotlin.a.a(LazyThreadSafetyMode.NONE, new b9d(this, 8));

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final void initView(View view, Bundle bundle) {
        view.getClass();
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        View viewFindViewById = view.findViewById(R.id.root_layout);
        viewFindViewById.getClass();
        this.a = viewFindViewById;
        View viewFindViewById2 = view.findViewById(R.id.iv_light);
        viewFindViewById2.getClass();
        this.c = viewFindViewById2;
        View viewFindViewById3 = view.findViewById(R.id.iv_close);
        viewFindViewById3.getClass();
        this.b = viewFindViewById3;
        viewFindViewById3.setOnClickListener(new View.OnClickListener() { // from class: dxd
            public final void onClick(View view2) {
                this.a.dismiss();
            }
        });
        OnlineImageView onlineImageViewFindViewById = view.findViewById(R.id.iv);
        AppCompatImageView appCompatImageViewFindViewById = view.findViewById(R.id.iv_level);
        TextView textViewFindViewById = view.findViewById(R.id.tv);
        Bundle arguments = getArguments();
        int i = arguments != null ? arguments.getInt("level") : 0;
        textViewFindViewById.setText(getString(R.string.level_up_in_room, new Object[]{Integer.valueOf(i)}));
        Bundle arguments2 = getArguments();
        int i2 = arguments2 != null ? arguments2.getInt("type") : 0;
        if (i2 == 0) {
            Integer numZ = n50.z(i / 10, this.e);
            onlineImageViewFindViewById.setResourceOnlineId(numZ != null ? numZ.intValue() : R.string.ic_room_ml_up10);
            if (i >= 0 && i < 40) {
                appCompatImageViewFindViewById.setImageResource(R.mipmap.ic_room_level_up_bg_1);
            } else if (40 > i || i >= 70) {
                appCompatImageViewFindViewById.setImageResource(R.mipmap.ic_room_level_up_bg_3);
            } else {
                appCompatImageViewFindViewById.setImageResource(R.mipmap.ic_room_level_up_bg_2);
            }
        } else if (i2 == 1) {
            Integer numZ2 = n50.z(i / 10, this.d);
            onlineImageViewFindViewById.setResourceOnlineId(numZ2 != null ? numZ2.intValue() : R.string.ic_room_cf_up15);
            if (i >= 0 && i < 50) {
                appCompatImageViewFindViewById.setImageResource(R.mipmap.ic_room_level_up_bg_1);
            } else if (50 > i || i >= 100) {
                appCompatImageViewFindViewById.setImageResource(R.mipmap.ic_room_level_up_bg_3);
            } else {
                appCompatImageViewFindViewById.setImageResource(R.mipmap.ic_room_level_up_bg_2);
            }
        }
        ((AnimatorSet) this.f.getValue()).start();
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final int setContentLayout() {
        return R.layout.dialog_level_up_in_room;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final int setWindowAnimations() {
        return 0;
    }
}