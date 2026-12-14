package com.wooya.mobile.room.avroom.dialog.foreground;

import com.wooya.mobile.R;

import android.view.View;
import com.juxiao.androidx.widget.DrawableTextView;
import com.wooya.mobile.base.fragment.BaseCustomDialogFragment;
import kotlin.Metadata;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Host / Room Master View
 * Detected Roles: Room Master / Host Perspective
 * Domain Role Signals: RoomMasterBackgroundDialog
 */

public final class RoomMasterBackgroundDialog extends BaseCustomDialogFragment {
    public DrawableTextView d;

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final void S6(View view) {
        this.d = view.findViewById(R.id.dt_confirm);
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final void U6() {
        DrawableTextView drawableTextView = this.d;
        if (drawableTextView != null) {
            drawableTextView.setOnClickListener(new View.OnClickListener() { // from class: k0b
                public final void onClick(View view) {
                    this.a.dismiss();
                }
            });
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final int setContentLayout() {
        return R.layout.dialog_layout_room_master_background;
    }
}