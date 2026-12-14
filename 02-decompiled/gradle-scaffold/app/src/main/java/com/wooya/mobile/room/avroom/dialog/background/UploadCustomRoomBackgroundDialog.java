package com.wooya.mobile.room.avroom.dialog.background;

import com.wooya.mobile.R;

import android.view.View;
import android.view.Window;
import androidx.appcompat.widget.AppCompatTextView;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import com.wooya.mobile.base.fragment.BaseCustomDialogFragment;
import kotlin.Metadata;

public final class UploadCustomRoomBackgroundDialog extends BaseCustomDialogFragment {
    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final void S6(View view) {
        AppCompatTextView appCompatTextViewFindViewById = view.findViewById(R.id.tv_success_tip);
        if (appCompatTextViewFindViewById != null) {
            appCompatTextViewFindViewById.setText(StringUtils.INSTANCE.toRichText(R.string.upload_success_audit, getResources().getString(R.string.upload_success_audit2), -347323));
        }
        View viewFindViewById = view.findViewById(R.id.root_layout);
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: urd
                public final void onClick(View view2) {
                    this.a.dismiss();
                }
            });
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final int setContentLayout() {
        return R.layout.dialog_layout_upload_custom_room_background;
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
        window.setLayout(-1, n10.N(this.c));
    }
}