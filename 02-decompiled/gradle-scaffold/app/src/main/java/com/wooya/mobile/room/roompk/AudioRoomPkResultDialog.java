package com.wooya.mobile.room.roompk;

import com.wooya.mobile.R;

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.compose.ui.platform.ComposeView;
import com.tongdaxing.xchat_core.manager.room.AvRoomAudioPkData;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.room.bean.RoomInfo;
import com.tongdaxing.xchat_core.room.bean.roompk.ImAudioPkScoreBean;
import com.tongdaxing.xchat_core.room.bean.roompk.ImAudioPkSenderBean;
import com.tongdaxing.xchat_core.room.bean.roompk.ImVoiceRoomResultBean;
import com.tongdaxing.xchat_core.room.bean.roompk.InvitePkUserInfo;
import com.wooya.mobile.room.roompk.presenter.AudioRoomPkPresenter;
import defpackage.af0;
import defpackage.i43;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;

@ev2(AudioRoomPkPresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats)
 */
public final class AudioRoomPkResultDialog extends AudioRoomPkOperationBaseDialog {
    public ImVoiceRoomResultBean c;
    public final ta7 d = kotlin.a.b(new af0(this, 0));

    @Override // defpackage.o46
    public final void i6(InvitePkUserInfo invitePkUserInfo, long j) {
        RoomInfo currentRoomInfo;
        AvRoomDataManager avRoomDataManager = AvRoomDataManager.get();
        long roomId = (avRoomDataManager == null || (currentRoomInfo = avRoomDataManager.getCurrentRoomInfo()) == null) ? 0L : currentRoomInfo.getRoomId();
        String avatar = invitePkUserInfo.getAvatar();
        Bundle bundleD = pze.d(roomId, "roomId");
        bundleD.putLong("inviteRoomId", j);
        bundleD.putLong("countDown", 60000L);
        bundleD.putString("head", avatar);
        AudioRoomPkInvateWaitTimeDialog audioRoomPkInvateWaitTimeDialog = new AudioRoomPkInvateWaitTimeDialog();
        audioRoomPkInvateWaitTimeDialog.setArguments(bundleD);
        audioRoomPkInvateWaitTimeDialog.show(getParentFragmentManager(), "AudioRoomPkInvateWaitTimeDialog");
        dismiss();
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final void initArguments(Bundle bundle) {
        List<ImAudioPkSenderBean> otherMicTopList;
        ImAudioPkSenderBean imAudioPkSenderBean;
        List<ImAudioPkSenderBean> micTopList;
        ImAudioPkSenderBean imAudioPkSenderBean2;
        bundle.getClass();
        super.initArguments(bundle);
        Serializable serializable = bundle.getSerializable("data");
        ImVoiceRoomResultBean imVoiceRoomResultBean = serializable instanceof ImVoiceRoomResultBean ? (ImVoiceRoomResultBean) serializable : null;
        this.c = imVoiceRoomResultBean;
        if (imVoiceRoomResultBean == null) {
            dismiss();
            return;
        }
        AvRoomAudioPkData avRoomAudioPkData = AvRoomAudioPkData.INSTANCE;
        HashMap<Long, ImAudioPkScoreBean> micPkScoreList = avRoomAudioPkData.getMicPkScoreList();
        ImVoiceRoomResultBean imVoiceRoomResultBean2 = this.c;
        long j = 0;
        HashMap<Long, ImAudioPkScoreBean> otherMicPkScoreList = avRoomAudioPkData.getOtherMicPkScoreList();
        ImVoiceRoomResultBean imVoiceRoomResultBean3 = this.c;
        if (imVoiceRoomResultBean3 != null && (otherMicTopList = imVoiceRoomResultBean3.getOtherMicTopList()) != null && (imAudioPkSenderBean = (ImAudioPkSenderBean) CollectionsKt.N(0, otherMicTopList)) != null) {
            j = imAudioPkSenderBean.uid;
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final void initView(View view, Bundle bundle) {
        view.getClass();
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final View onBindView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        Context contextRequireContext = requireContext();
        contextRequireContext.getClass();
        ComposeView composeView = new ComposeView(contextRequireContext, (AttributeSet) null, 6);
        composeView.setBackgroundColor(0);
        nh7 viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        composeView.setViewCompositionStrategy(new e3c(viewLifecycleOwner.getLifecycle()));
        composeView.setContent(new androidx.compose.runtime.internal.a(-2101226264, true, new i43(9, this, composeView)));
        return composeView;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        Dialog dialog = getDialog();
        dialog.getClass();
        Window window = dialog.getWindow();
        window.getClass();
        View viewOnBindView = onBindView(layoutInflater, (ViewGroup) window.findViewById(R.id.content));
        window.setLayout(-1, -1);
        window.setBackgroundDrawable(new ColorDrawable(0));
        window.setGravity(17);
        return viewOnBindView;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final int setContentLayout() {
        return 0;
    }
}