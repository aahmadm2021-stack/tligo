package com.wooya.mobile.room.avroom.fragment.setting;

import com.wooya.mobile.R;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import androidx.databinding.DataBinderMapperImpl;
import androidx.fragment.app.FragmentActivity;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.manager.config.AudienceConfigManager;
import com.tongdaxing.xchat_core.room.bean.settings.RoomVoiceConfig;
import com.tongdaxing.xchat_core.room.presenter.RoomSettingsPresenter;
import com.tongdaxing.xchat_core.room.view.IRoomSettingView;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.tongdaxing.xchat_core.statistic.FirebaseEventId;
import com.tongdaxing.xchat_core.utils.FirebaseStatisticManager;
import com.wooya.mobile.base.fragment.BaseMvpFragment;
import com.wooya.mobile.room.avroom.fragment.setting.RoomVoiceEffectSettingFragment;
import defpackage.cva;
import defpackage.ki8;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.a;
import kotlin.jvm.internal.Intrinsics;

@ev2(RoomSettingsPresenter.class)
public final class RoomVoiceEffectSettingFragment extends BaseMvpFragment<IRoomSettingView, RoomSettingsPresenter> implements IRoomSettingView, ki8 {
    public wh a;
    public final ta7 b = a.a(LazyThreadSafetyMode.NONE, new cva(28));

    public final RoomVoiceConfig R6() {
        Object value = this.b.getValue();
        value.getClass();
        return (RoomVoiceConfig) value;
    }

    public final void S6(String str, boolean z) {
        if (z && !TextUtils.isEmpty(str)) {
            FirebaseStatisticManager.onFirebaseEvent(str);
        }
        R6().checkAllNoticeOpenState();
        wh whVar = this.a;
        if (whVar != null) {
            whVar.j(R6());
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }

    public final int getRootLayoutId() {
        return 0;
    }

    public final View onBindView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        int i = wh.g;
        DataBinderMapperImpl dataBinderMapperImpl = r23.a;
        wh whVarInflateInternal = hbe.inflateInternal(layoutInflater, R.layout.activity_room_settings_audio_effect, viewGroup, false, (Object) null);
        whVarInflateInternal.setLifecycleOwner(getViewLifecycleOwner());
        this.a = whVarInflateInternal;
        View root = whVarInflateInternal.getRoot();
        root.getClass();
        return root;
    }

    public final void onDestroyView() {
        super.onDestroyView();
        AudienceConfigManager.bindRoomVoiceConfig(R6());
        DemoCache.saveRoomVoiceConfig(R6());
    }

    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        wh whVar = this.a;
        if (whVar == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        whVar.a.setOnClickListener(new View.OnClickListener() { // from class: n3b
            public final void onClick(View view2) {
                cc9 onBackPressedDispatcher;
                FragmentActivity activity = this.a.getActivity();
                if (activity == null || (onBackPressedDispatcher = activity.getOnBackPressedDispatcher()) == null) {
                    return;
                }
                onBackPressedDispatcher.c();
            }
        });
        wh whVar2 = this.a;
        if (whVar2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        whVar2.j(R6());
        wh whVar3 = this.a;
        if (whVar3 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        whVar3.b.setOnClickListener(new View.OnClickListener() { // from class: o3b
            public final void onClick(View view2) {
                RoomVoiceEffectSettingFragment roomVoiceEffectSettingFragment = this.a;
                wh whVar4 = roomVoiceEffectSettingFragment.a;
                if (whVar4 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                roomVoiceEffectSettingFragment.R6().allNoticeChanged(whVar4.b.isChecked());
                wh whVar5 = roomVoiceEffectSettingFragment.a;
                if (whVar5 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                whVar5.j(roomVoiceEffectSettingFragment.R6());
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Room_Multi_Effect_Room_Click_All_1770);
            }
        });
        wh whVar4 = this.a;
        if (whVar4 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        final int i = 0;
        whVar4.c.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener(this) { // from class: p3b
            public final /* synthetic */ RoomVoiceEffectSettingFragment b;

            {
                this.b = this;
            }

            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                int i2 = i;
                RoomVoiceEffectSettingFragment roomVoiceEffectSettingFragment = this.b;
                switch (i2) {
                    case 0:
                        compoundButton.getClass();
                        wh whVar5 = roomVoiceEffectSettingFragment.a;
                        if (whVar5 == null) {
                            Intrinsics.h("_binding");
                            throw null;
                        }
                        boolean zIsChecked = whVar5.c.isChecked();
                        roomVoiceEffectSettingFragment.R6().setCarEnable(zIsChecked);
                        roomVoiceEffectSettingFragment.S6(FirebaseEventId.Room_Multi_Effect_Room_Click_Ride_1770, zIsChecked);
                        return;
                    case 1:
                        compoundButton.getClass();
                        wh whVar6 = roomVoiceEffectSettingFragment.a;
                        if (whVar6 == null) {
                            Intrinsics.h("_binding");
                            throw null;
                        }
                        boolean zIsChecked2 = whVar6.d.isChecked();
                        roomVoiceEffectSettingFragment.R6().setGiftEnable(zIsChecked2);
                        roomVoiceEffectSettingFragment.S6(FirebaseEventId.Room_Multi_Effect_Room_Click_Gift_1770, zIsChecked2);
                        return;
                    default:
                        compoundButton.getClass();
                        wh whVar7 = roomVoiceEffectSettingFragment.a;
                        if (whVar7 == null) {
                            Intrinsics.h("_binding");
                            throw null;
                        }
                        boolean zIsChecked3 = whVar7.e.isChecked();
                        roomVoiceEffectSettingFragment.R6().setGiftComboSound(zIsChecked3);
                        roomVoiceEffectSettingFragment.S6(UiStateKt.toastDefault, zIsChecked3);
                        return;
                }
            }
        });
        wh whVar5 = this.a;
        if (whVar5 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        final int i2 = 1;
        whVar5.d.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener(this) { // from class: p3b
            public final /* synthetic */ RoomVoiceEffectSettingFragment b;

            {
                this.b = this;
            }

            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                int i3 = i2;
                RoomVoiceEffectSettingFragment roomVoiceEffectSettingFragment = this.b;
                switch (i3) {
                    case 0:
                        compoundButton.getClass();
                        wh whVar6 = roomVoiceEffectSettingFragment.a;
                        if (whVar6 == null) {
                            Intrinsics.h("_binding");
                            throw null;
                        }
                        boolean zIsChecked = whVar6.c.isChecked();
                        roomVoiceEffectSettingFragment.R6().setCarEnable(zIsChecked);
                        roomVoiceEffectSettingFragment.S6(FirebaseEventId.Room_Multi_Effect_Room_Click_Ride_1770, zIsChecked);
                        return;
                    case 1:
                        compoundButton.getClass();
                        wh whVar7 = roomVoiceEffectSettingFragment.a;
                        if (whVar7 == null) {
                            Intrinsics.h("_binding");
                            throw null;
                        }
                        boolean zIsChecked2 = whVar7.d.isChecked();
                        roomVoiceEffectSettingFragment.R6().setGiftEnable(zIsChecked2);
                        roomVoiceEffectSettingFragment.S6(FirebaseEventId.Room_Multi_Effect_Room_Click_Gift_1770, zIsChecked2);
                        return;
                    default:
                        compoundButton.getClass();
                        wh whVar8 = roomVoiceEffectSettingFragment.a;
                        if (whVar8 == null) {
                            Intrinsics.h("_binding");
                            throw null;
                        }
                        boolean zIsChecked3 = whVar8.e.isChecked();
                        roomVoiceEffectSettingFragment.R6().setGiftComboSound(zIsChecked3);
                        roomVoiceEffectSettingFragment.S6(UiStateKt.toastDefault, zIsChecked3);
                        return;
                }
            }
        });
        wh whVar6 = this.a;
        if (whVar6 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        final int i3 = 2;
        whVar6.e.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener(this) { // from class: p3b
            public final /* synthetic */ RoomVoiceEffectSettingFragment b;

            {
                this.b = this;
            }

            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                int i4 = i3;
                RoomVoiceEffectSettingFragment roomVoiceEffectSettingFragment = this.b;
                switch (i4) {
                    case 0:
                        compoundButton.getClass();
                        wh whVar7 = roomVoiceEffectSettingFragment.a;
                        if (whVar7 == null) {
                            Intrinsics.h("_binding");
                            throw null;
                        }
                        boolean zIsChecked = whVar7.c.isChecked();
                        roomVoiceEffectSettingFragment.R6().setCarEnable(zIsChecked);
                        roomVoiceEffectSettingFragment.S6(FirebaseEventId.Room_Multi_Effect_Room_Click_Ride_1770, zIsChecked);
                        return;
                    case 1:
                        compoundButton.getClass();
                        wh whVar8 = roomVoiceEffectSettingFragment.a;
                        if (whVar8 == null) {
                            Intrinsics.h("_binding");
                            throw null;
                        }
                        boolean zIsChecked2 = whVar8.d.isChecked();
                        roomVoiceEffectSettingFragment.R6().setGiftEnable(zIsChecked2);
                        roomVoiceEffectSettingFragment.S6(FirebaseEventId.Room_Multi_Effect_Room_Click_Gift_1770, zIsChecked2);
                        return;
                    default:
                        compoundButton.getClass();
                        wh whVar9 = roomVoiceEffectSettingFragment.a;
                        if (whVar9 == null) {
                            Intrinsics.h("_binding");
                            throw null;
                        }
                        boolean zIsChecked3 = whVar9.e.isChecked();
                        roomVoiceEffectSettingFragment.R6().setGiftComboSound(zIsChecked3);
                        roomVoiceEffectSettingFragment.S6(UiStateKt.toastDefault, zIsChecked3);
                        return;
                }
            }
        });
    }

    @Override // defpackage.ki8
    public final void d5(boolean z) {
    }
}