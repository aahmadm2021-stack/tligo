package com.wooya.mobile.room.roompk;

import android.content.Context;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.platform.ComposeView;
import com.tongdaxing.xchat_core.room.bean.roompk.ImAudioPkScoreBean;
import com.tongdaxing.xchat_core.room.bean.roompk.ImVoiceRoomResultBean;
import com.wooya.mobile.room.roompk.AudioRoomPkMvpDialog;
import com.wooya.mobile.room.roompk.presenter.AudioRoomPkPresenter;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

@ev2(AudioRoomPkPresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats)
 */
public final class AudioRoomPkMvpDialog extends AudioRoomPkOperationBaseDialog {
    public final ta7 c;
    public final ta7 d;
    public final ta7 e;

    public AudioRoomPkMvpDialog() {
        final int i = 0;
        this.c = kotlin.a.b(new Function0(this) { // from class: pd0
            public final /* synthetic */ AudioRoomPkMvpDialog b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i2 = i;
                AudioRoomPkMvpDialog audioRoomPkMvpDialog = this.b;
                switch (i2) {
                    case 0:
                        Bundle arguments = audioRoomPkMvpDialog.getArguments();
                        Serializable serializable = arguments != null ? arguments.getSerializable("data") : null;
                        if (serializable instanceof ImVoiceRoomResultBean) {
                            return (ImVoiceRoomResultBean) serializable;
                        }
                        return null;
                    case 1:
                        Bundle arguments2 = audioRoomPkMvpDialog.getArguments();
                        if (arguments2 != null) {
                            return (ImAudioPkScoreBean) arguments2.getParcelable("leftUser");
                        }
                        return null;
                    default:
                        Bundle arguments3 = audioRoomPkMvpDialog.getArguments();
                        if (arguments3 != null) {
                            return (ImAudioPkScoreBean) arguments3.getParcelable("rightUser");
                        }
                        return null;
                }
            }
        });
        final int i2 = 1;
        this.d = kotlin.a.b(new Function0(this) { // from class: pd0
            public final /* synthetic */ AudioRoomPkMvpDialog b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i3 = i2;
                AudioRoomPkMvpDialog audioRoomPkMvpDialog = this.b;
                switch (i3) {
                    case 0:
                        Bundle arguments = audioRoomPkMvpDialog.getArguments();
                        Serializable serializable = arguments != null ? arguments.getSerializable("data") : null;
                        if (serializable instanceof ImVoiceRoomResultBean) {
                            return (ImVoiceRoomResultBean) serializable;
                        }
                        return null;
                    case 1:
                        Bundle arguments2 = audioRoomPkMvpDialog.getArguments();
                        if (arguments2 != null) {
                            return (ImAudioPkScoreBean) arguments2.getParcelable("leftUser");
                        }
                        return null;
                    default:
                        Bundle arguments3 = audioRoomPkMvpDialog.getArguments();
                        if (arguments3 != null) {
                            return (ImAudioPkScoreBean) arguments3.getParcelable("rightUser");
                        }
                        return null;
                }
            }
        });
        final int i3 = 2;
        this.e = kotlin.a.b(new Function0(this) { // from class: pd0
            public final /* synthetic */ AudioRoomPkMvpDialog b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i4 = i3;
                AudioRoomPkMvpDialog audioRoomPkMvpDialog = this.b;
                switch (i4) {
                    case 0:
                        Bundle arguments = audioRoomPkMvpDialog.getArguments();
                        Serializable serializable = arguments != null ? arguments.getSerializable("data") : null;
                        if (serializable instanceof ImVoiceRoomResultBean) {
                            return (ImVoiceRoomResultBean) serializable;
                        }
                        return null;
                    case 1:
                        Bundle arguments2 = audioRoomPkMvpDialog.getArguments();
                        if (arguments2 != null) {
                            return (ImAudioPkScoreBean) arguments2.getParcelable("leftUser");
                        }
                        return null;
                    default:
                        Bundle arguments3 = audioRoomPkMvpDialog.getArguments();
                        if (arguments3 != null) {
                            return (ImAudioPkScoreBean) arguments3.getParcelable("rightUser");
                        }
                        return null;
                }
            }
        });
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
        composeView.setContent(new androidx.compose.runtime.internal.a(-1640621772, true, new a(this, 0)));
        return composeView;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final int setContentLayout() {
        return 0;
    }
}