package com.wooya.mobile.room.dialog;

import android.R;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.tongdaxing.xchat_core.room.bean.LianMicroStatusInfo;
import com.tongdaxing.xchat_core.user.bean.user.UserInfo;
import com.tongdaxing.xchat_core.user.core.user.IUserCore;
import com.wooya.mobile.base.fragment.BaseDialogFragment;
import com.wooya.mobile.room.avroom.fragment.video.VideoRoomSlaveDetailsFragment;

public class LianMicroWaitDialog extends BaseDialogFragment {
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
        View viewInflate = layoutInflater.inflate(R.layout.dialog_lian_micro_wait, window.findViewById(R.id.content), false);
        window.setLayout(-1, -2);
        window.setBackgroundDrawable(new ColorDrawable(0));
        window.setWindowAnimations(R.style.WindowBottomAnimationStyle);
        window.setGravity(80);
        setCancelable(true);
        return viewInflate;
    }

    public final void onDestroyView() {
        this.d = null;
        super/*androidx.fragment.app.DialogFragment*/.onDestroyView();
    }

    @Override // com.wooya.mobile.base.fragment.BaseDialogFragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.findViewById(R.id.btn_room_lian_micro_cancel).setOnClickListener(new View.OnClickListener() { // from class: vg7
            public final void onClick(View view2) {
                VideoRoomSlaveDetailsFragment videoRoomSlaveDetailsFragment = this.a.d;
                if (videoRoomSlaveDetailsFragment != null) {
                    jm3 dialogManager = videoRoomSlaveDetailsFragment.getDialogManager();
                    if (dialogManager != null) {
                        dialogManager.p();
                    }
                    videoRoomSlaveDetailsFragment.getMvpPresenter().D();
                }
            }
        });
        UserInfo cacheLoginUserInfo = fo2.c(IUserCore.class).getCacheLoginUserInfo();
        if (cacheLoginUserInfo != null) {
            com.tongdaxing.erban.libcommon.glide.a.e(view.findViewById(R.id.iv_room_lian_micro_avatar), cacheLoginUserInfo.getAvatar(), true, 200);
        }
        if (this.c != null) {
            view.findViewById(R.id.tv_content).setText(getString(R.string.apply_connecting_micro, new Object[]{getString(this.c.isAudioMicroType() ? R.string.msg_type_audio : R.string.video)}));
        }
    }
}