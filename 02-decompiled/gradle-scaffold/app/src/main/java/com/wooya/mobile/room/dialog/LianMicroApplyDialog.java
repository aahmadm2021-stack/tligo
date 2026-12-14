package com.wooya.mobile.room.dialog;

import android.R;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.tongdaxing.xchat_core.room.bean.LianMicroStatusInfo;
import com.wooya.mobile.base.fragment.BaseDialogFragment;
import com.wooya.mobile.room.avroom.fragment.video.VideoRoomSlaveDetailsFragment;
import com.wooya.mobile.room.dialog.LianMicroApplyDialog;

public class LianMicroApplyDialog extends BaseDialogFragment {
    public LianMicroStatusInfo c;
    public VideoRoomSlaveDetailsFragment d;

    public final void onCreate(Bundle bundle) {
        super/*androidx.fragment.app.DialogFragment*/.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.c = (LianMicroStatusInfo) arguments.getSerializable("status_info");
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseDialogFragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Window window = getDialog().getWindow();
        View viewInflate = layoutInflater.inflate(R.layout.dialog_lian_micro_apply, window.findViewById(R.id.content), false);
        window.setLayout(-1, -2);
        window.setBackgroundDrawable(new ColorDrawable(0));
        window.setWindowAnimations(R.style.WindowBottomAnimationStyle);
        window.setGravity(80);
        setCancelable(true);
        viewInflate.findViewById(R.id.btn_room_lian_micro_video).setOnClickListener(new View.OnClickListener() { // from class: sg7
            public final void onClick(View view) {
                LianMicroApplyDialog lianMicroApplyDialog = this.a;
                lianMicroApplyDialog.checkPermission(new ug7(lianMicroApplyDialog, 0), R.string.ask_again, "android.permission.CAMERA", "android.permission.RECORD_AUDIO");
            }
        });
        viewInflate.findViewById(R.id.btn_room_lian_micro_audio).setOnClickListener(new View.OnClickListener() { // from class: tg7
            public final void onClick(View view) {
                LianMicroApplyDialog lianMicroApplyDialog = this.a;
                lianMicroApplyDialog.checkPermission(new ug7(lianMicroApplyDialog, 1), R.string.ask_again, "android.permission.RECORD_AUDIO");
            }
        });
        viewInflate.findViewById(R.id.tv_room_lian_micro_online_num).setText(getString(R.string.current_apply_count, new Object[]{Integer.valueOf(this.c.getConnectNum())}));
        return viewInflate;
    }

    public final void onDestroyView() {
        this.d = null;
        super/*androidx.fragment.app.DialogFragment*/.onDestroyView();
    }
}