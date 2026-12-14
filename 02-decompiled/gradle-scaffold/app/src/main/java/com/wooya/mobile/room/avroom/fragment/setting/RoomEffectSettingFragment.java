package com.wooya.mobile.room.avroom.fragment.setting;

import com.wooya.mobile.R;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import androidx.databinding.DataBinderMapperImpl;
import androidx.fragment.app.FragmentActivity;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.manager.config.AudienceConfigManager;
import com.tongdaxing.xchat_core.room.bean.settings.AudienceRoomConfig;
import com.tongdaxing.xchat_core.room.presenter.RoomSettingsPresenter;
import com.tongdaxing.xchat_core.room.view.IRoomSettingView;
import com.tongdaxing.xchat_core.statistic.FirebaseEventId;
import com.tongdaxing.xchat_core.utils.FirebaseStatisticManager;
import com.wooya.mobile.base.fragment.BaseMvpFragment;
import com.wooya.mobile.room.avroom.fragment.setting.RoomEffectSettingFragment;
import defpackage.cva;
import defpackage.ki8;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.a;
import kotlin.jvm.internal.Intrinsics;

@ev2(RoomSettingsPresenter.class)
public final class RoomEffectSettingFragment extends BaseMvpFragment<IRoomSettingView, RoomSettingsPresenter> implements IRoomSettingView, ki8 {
    public yh a;
    public final ta7 b = a.a(LazyThreadSafetyMode.NONE, new cva(9));

    public final AudienceRoomConfig R6() {
        Object value = this.b.getValue();
        value.getClass();
        return (AudienceRoomConfig) value;
    }

    public final void S6(String str, boolean z) {
        if (z) {
            FirebaseStatisticManager.onFirebaseEvent(str);
        }
        R6().checkAllNoticeOpenState();
        yh yhVar = this.a;
        if (yhVar != null) {
            yhVar.j(R6());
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
        int i = yh.k;
        DataBinderMapperImpl dataBinderMapperImpl = r23.a;
        yh yhVarInflateInternal = hbe.inflateInternal(layoutInflater, R.layout.activity_room_settings_by_audience, viewGroup, false, (Object) null);
        yhVarInflateInternal.setLifecycleOwner(getViewLifecycleOwner());
        this.a = yhVarInflateInternal;
        View root = yhVarInflateInternal.getRoot();
        root.getClass();
        return root;
    }

    public final void onDestroyView() {
        super.onDestroyView();
        AudienceConfigManager.bindRoomConfig(R6());
        DemoCache.saveAudienceRoomConfig(R6());
    }

    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        yh yhVar = this.a;
        if (yhVar == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        yhVar.a.setOnClickListener(new View.OnClickListener() { // from class: vwa
            public final void onClick(View view2) {
                cc9 onBackPressedDispatcher;
                FragmentActivity activity = this.a.getActivity();
                if (activity == null || (onBackPressedDispatcher = activity.getOnBackPressedDispatcher()) == null) {
                    return;
                }
                onBackPressedDispatcher.c();
            }
        });
        yh yhVar2 = this.a;
        if (yhVar2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        yhVar2.j(R6());
        yh yhVar3 = this.a;
        if (yhVar3 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        yhVar3.b.setOnClickListener(new View.OnClickListener() { // from class: wwa
            public final void onClick(View view2) {
                RoomEffectSettingFragment roomEffectSettingFragment = this.a;
                AudienceRoomConfig audienceRoomConfigR6 = roomEffectSettingFragment.R6();
                yh yhVar4 = roomEffectSettingFragment.a;
                if (yhVar4 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                audienceRoomConfigR6.allNoticeChanged(yhVar4.b.isChecked());
                yh yhVar5 = roomEffectSettingFragment.a;
                if (yhVar5 != null) {
                    yhVar5.j(roomEffectSettingFragment.R6());
                } else {
                    Intrinsics.h("_binding");
                    throw null;
                }
            }
        });
        yh yhVar4 = this.a;
        if (yhVar4 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        final int i = 0;
        yhVar4.c.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener(this) { // from class: xwa
            public final /* synthetic */ RoomEffectSettingFragment b;

            {
                this.b = this;
            }

            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                int i2 = i;
                RoomEffectSettingFragment roomEffectSettingFragment = this.b;
                switch (i2) {
                    case 0:
                        compoundButton.getClass();
                        yh yhVar5 = roomEffectSettingFragment.a;
                        if (yhVar5 == null) {
                            Intrinsics.h("_binding");
                            throw null;
                        }
                        boolean zIsChecked = yhVar5.c.isChecked();
                        roomEffectSettingFragment.R6().setCoinReturnNotice(zIsChecked);
                        roomEffectSettingFragment.S6(FirebaseEventId.click_lucky_gift_notifications, zIsChecked);
                        return;
                    case 1:
                        compoundButton.getClass();
                        yh yhVar6 = roomEffectSettingFragment.a;
                        if (yhVar6 == null) {
                            Intrinsics.h("_binding");
                            throw null;
                        }
                        boolean zIsChecked2 = yhVar6.d.isChecked();
                        roomEffectSettingFragment.R6().setGiftAnnouncementNotice(zIsChecked2);
                        roomEffectSettingFragment.S6(FirebaseEventId.click_gift_announcement, zIsChecked2);
                        return;
                    case 2:
                        compoundButton.getClass();
                        yh yhVar7 = roomEffectSettingFragment.a;
                        if (yhVar7 == null) {
                            Intrinsics.h("_binding");
                            throw null;
                        }
                        boolean zIsChecked3 = yhVar7.h.isChecked();
                        roomEffectSettingFragment.R6().setRoomEntryInformationNotice(zIsChecked3);
                        roomEffectSettingFragment.S6(FirebaseEventId.click_room_entry_information, zIsChecked3);
                        return;
                    case 3:
                        compoundButton.getClass();
                        yh yhVar8 = roomEffectSettingFragment.a;
                        if (yhVar8 == null) {
                            Intrinsics.h("_binding");
                            throw null;
                        }
                        boolean zIsChecked4 = yhVar8.f.isChecked();
                        roomEffectSettingFragment.R6().setGiftEffectNotice(zIsChecked4);
                        roomEffectSettingFragment.S6(FirebaseEventId.click_gift_special_effects, zIsChecked4);
                        return;
                    case 4:
                        compoundButton.getClass();
                        yh yhVar9 = roomEffectSettingFragment.a;
                        if (yhVar9 == null) {
                            Intrinsics.h("_binding");
                            throw null;
                        }
                        boolean zIsChecked5 = yhVar9.g.isChecked();
                        roomEffectSettingFragment.R6().setPublicScreenNewsNotice(zIsChecked5);
                        roomEffectSettingFragment.S6(FirebaseEventId.click_game_notifications, zIsChecked5);
                        return;
                    case 5:
                        compoundButton.getClass();
                        yh yhVar10 = roomEffectSettingFragment.a;
                        if (yhVar10 == null) {
                            Intrinsics.h("_binding");
                            throw null;
                        }
                        boolean zIsChecked6 = yhVar10.i.isChecked();
                        roomEffectSettingFragment.R6().setRoomFloatShow(zIsChecked6);
                        roomEffectSettingFragment.S6(FirebaseEventId.click_float_notifications, zIsChecked6);
                        return;
                    default:
                        compoundButton.getClass();
                        yh yhVar11 = roomEffectSettingFragment.a;
                        if (yhVar11 == null) {
                            Intrinsics.h("_binding");
                            throw null;
                        }
                        roomEffectSettingFragment.R6().setGiftComboTip(yhVar11.e.isChecked());
                        return;
                }
            }
        });
        yh yhVar5 = this.a;
        if (yhVar5 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        final int i2 = 1;
        yhVar5.d.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener(this) { // from class: xwa
            public final /* synthetic */ RoomEffectSettingFragment b;

            {
                this.b = this;
            }

            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                int i3 = i2;
                RoomEffectSettingFragment roomEffectSettingFragment = this.b;
                switch (i3) {
                    case 0:
                        compoundButton.getClass();
                        yh yhVar6 = roomEffectSettingFragment.a;
                        if (yhVar6 == null) {
                            Intrinsics.h("_binding");
                            throw null;
                        }
                        boolean zIsChecked = yhVar6.c.isChecked();
                        roomEffectSettingFragment.R6().setCoinReturnNotice(zIsChecked);
                        roomEffectSettingFragment.S6(FirebaseEventId.click_lucky_gift_notifications, zIsChecked);
                        return;
                    case 1:
                        compoundButton.getClass();
                        yh yhVar7 = roomEffectSettingFragment.a;
                        if (yhVar7 == null) {
                            Intrinsics.h("_binding");
                            throw null;
                        }
                        boolean zIsChecked2 = yhVar7.d.isChecked();
                        roomEffectSettingFragment.R6().setGiftAnnouncementNotice(zIsChecked2);
                        roomEffectSettingFragment.S6(FirebaseEventId.click_gift_announcement, zIsChecked2);
                        return;
                    case 2:
                        compoundButton.getClass();
                        yh yhVar8 = roomEffectSettingFragment.a;
                        if (yhVar8 == null) {
                            Intrinsics.h("_binding");
                            throw null;
                        }
                        boolean zIsChecked3 = yhVar8.h.isChecked();
                        roomEffectSettingFragment.R6().setRoomEntryInformationNotice(zIsChecked3);
                        roomEffectSettingFragment.S6(FirebaseEventId.click_room_entry_information, zIsChecked3);
                        return;
                    case 3:
                        compoundButton.getClass();
                        yh yhVar9 = roomEffectSettingFragment.a;
                        if (yhVar9 == null) {
                            Intrinsics.h("_binding");
                            throw null;
                        }
                        boolean zIsChecked4 = yhVar9.f.isChecked();
                        roomEffectSettingFragment.R6().setGiftEffectNotice(zIsChecked4);
                        roomEffectSettingFragment.S6(FirebaseEventId.click_gift_special_effects, zIsChecked4);
                        return;
                    case 4:
                        compoundButton.getClass();
                        yh yhVar10 = roomEffectSettingFragment.a;
                        if (yhVar10 == null) {
                            Intrinsics.h("_binding");
                            throw null;
                        }
                        boolean zIsChecked5 = yhVar10.g.isChecked();
                        roomEffectSettingFragment.R6().setPublicScreenNewsNotice(zIsChecked5);
                        roomEffectSettingFragment.S6(FirebaseEventId.click_game_notifications, zIsChecked5);
                        return;
                    case 5:
                        compoundButton.getClass();
                        yh yhVar11 = roomEffectSettingFragment.a;
                        if (yhVar11 == null) {
                            Intrinsics.h("_binding");
                            throw null;
                        }
                        boolean zIsChecked6 = yhVar11.i.isChecked();
                        roomEffectSettingFragment.R6().setRoomFloatShow(zIsChecked6);
                        roomEffectSettingFragment.S6(FirebaseEventId.click_float_notifications, zIsChecked6);
                        return;
                    default:
                        compoundButton.getClass();
                        yh yhVar12 = roomEffectSettingFragment.a;
                        if (yhVar12 == null) {
                            Intrinsics.h("_binding");
                            throw null;
                        }
                        roomEffectSettingFragment.R6().setGiftComboTip(yhVar12.e.isChecked());
                        return;
                }
            }
        });
        yh yhVar6 = this.a;
        if (yhVar6 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        final int i3 = 2;
        yhVar6.h.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener(this) { // from class: xwa
            public final /* synthetic */ RoomEffectSettingFragment b;

            {
                this.b = this;
            }

            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                int i4 = i3;
                RoomEffectSettingFragment roomEffectSettingFragment = this.b;
                switch (i4) {
                    case 0:
                        compoundButton.getClass();
                        yh yhVar7 = roomEffectSettingFragment.a;
                        if (yhVar7 == null) {
                            Intrinsics.h("_binding");
                            throw null;
                        }
                        boolean zIsChecked = yhVar7.c.isChecked();
                        roomEffectSettingFragment.R6().setCoinReturnNotice(zIsChecked);
                        roomEffectSettingFragment.S6(FirebaseEventId.click_lucky_gift_notifications, zIsChecked);
                        return;
                    case 1:
                        compoundButton.getClass();
                        yh yhVar8 = roomEffectSettingFragment.a;
                        if (yhVar8 == null) {
                            Intrinsics.h("_binding");
                            throw null;
                        }
                        boolean zIsChecked2 = yhVar8.d.isChecked();
                        roomEffectSettingFragment.R6().setGiftAnnouncementNotice(zIsChecked2);
                        roomEffectSettingFragment.S6(FirebaseEventId.click_gift_announcement, zIsChecked2);
                        return;
                    case 2:
                        compoundButton.getClass();
                        yh yhVar9 = roomEffectSettingFragment.a;
                        if (yhVar9 == null) {
                            Intrinsics.h("_binding");
                            throw null;
                        }
                        boolean zIsChecked3 = yhVar9.h.isChecked();
                        roomEffectSettingFragment.R6().setRoomEntryInformationNotice(zIsChecked3);
                        roomEffectSettingFragment.S6(FirebaseEventId.click_room_entry_information, zIsChecked3);
                        return;
                    case 3:
                        compoundButton.getClass();
                        yh yhVar10 = roomEffectSettingFragment.a;
                        if (yhVar10 == null) {
                            Intrinsics.h("_binding");
                            throw null;
                        }
                        boolean zIsChecked4 = yhVar10.f.isChecked();
                        roomEffectSettingFragment.R6().setGiftEffectNotice(zIsChecked4);
                        roomEffectSettingFragment.S6(FirebaseEventId.click_gift_special_effects, zIsChecked4);
                        return;
                    case 4:
                        compoundButton.getClass();
                        yh yhVar11 = roomEffectSettingFragment.a;
                        if (yhVar11 == null) {
                            Intrinsics.h("_binding");
                            throw null;
                        }
                        boolean zIsChecked5 = yhVar11.g.isChecked();
                        roomEffectSettingFragment.R6().setPublicScreenNewsNotice(zIsChecked5);
                        roomEffectSettingFragment.S6(FirebaseEventId.click_game_notifications, zIsChecked5);
                        return;
                    case 5:
                        compoundButton.getClass();
                        yh yhVar12 = roomEffectSettingFragment.a;
                        if (yhVar12 == null) {
                            Intrinsics.h("_binding");
                            throw null;
                        }
                        boolean zIsChecked6 = yhVar12.i.isChecked();
                        roomEffectSettingFragment.R6().setRoomFloatShow(zIsChecked6);
                        roomEffectSettingFragment.S6(FirebaseEventId.click_float_notifications, zIsChecked6);
                        return;
                    default:
                        compoundButton.getClass();
                        yh yhVar13 = roomEffectSettingFragment.a;
                        if (yhVar13 == null) {
                            Intrinsics.h("_binding");
                            throw null;
                        }
                        roomEffectSettingFragment.R6().setGiftComboTip(yhVar13.e.isChecked());
                        return;
                }
            }
        });
        yh yhVar7 = this.a;
        if (yhVar7 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        final int i4 = 3;
        yhVar7.f.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener(this) { // from class: xwa
            public final /* synthetic */ RoomEffectSettingFragment b;

            {
                this.b = this;
            }

            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                int i5 = i4;
                RoomEffectSettingFragment roomEffectSettingFragment = this.b;
                switch (i5) {
                    case 0:
                        compoundButton.getClass();
                        yh yhVar8 = roomEffectSettingFragment.a;
                        if (yhVar8 == null) {
                            Intrinsics.h("_binding");
                            throw null;
                        }
                        boolean zIsChecked = yhVar8.c.isChecked();
                        roomEffectSettingFragment.R6().setCoinReturnNotice(zIsChecked);
                        roomEffectSettingFragment.S6(FirebaseEventId.click_lucky_gift_notifications, zIsChecked);
                        return;
                    case 1:
                        compoundButton.getClass();
                        yh yhVar9 = roomEffectSettingFragment.a;
                        if (yhVar9 == null) {
                            Intrinsics.h("_binding");
                            throw null;
                        }
                        boolean zIsChecked2 = yhVar9.d.isChecked();
                        roomEffectSettingFragment.R6().setGiftAnnouncementNotice(zIsChecked2);
                        roomEffectSettingFragment.S6(FirebaseEventId.click_gift_announcement, zIsChecked2);
                        return;
                    case 2:
                        compoundButton.getClass();
                        yh yhVar10 = roomEffectSettingFragment.a;
                        if (yhVar10 == null) {
                            Intrinsics.h("_binding");
                            throw null;
                        }
                        boolean zIsChecked3 = yhVar10.h.isChecked();
                        roomEffectSettingFragment.R6().setRoomEntryInformationNotice(zIsChecked3);
                        roomEffectSettingFragment.S6(FirebaseEventId.click_room_entry_information, zIsChecked3);
                        return;
                    case 3:
                        compoundButton.getClass();
                        yh yhVar11 = roomEffectSettingFragment.a;
                        if (yhVar11 == null) {
                            Intrinsics.h("_binding");
                            throw null;
                        }
                        boolean zIsChecked4 = yhVar11.f.isChecked();
                        roomEffectSettingFragment.R6().setGiftEffectNotice(zIsChecked4);
                        roomEffectSettingFragment.S6(FirebaseEventId.click_gift_special_effects, zIsChecked4);
                        return;
                    case 4:
                        compoundButton.getClass();
                        yh yhVar12 = roomEffectSettingFragment.a;
                        if (yhVar12 == null) {
                            Intrinsics.h("_binding");
                            throw null;
                        }
                        boolean zIsChecked5 = yhVar12.g.isChecked();
                        roomEffectSettingFragment.R6().setPublicScreenNewsNotice(zIsChecked5);
                        roomEffectSettingFragment.S6(FirebaseEventId.click_game_notifications, zIsChecked5);
                        return;
                    case 5:
                        compoundButton.getClass();
                        yh yhVar13 = roomEffectSettingFragment.a;
                        if (yhVar13 == null) {
                            Intrinsics.h("_binding");
                            throw null;
                        }
                        boolean zIsChecked6 = yhVar13.i.isChecked();
                        roomEffectSettingFragment.R6().setRoomFloatShow(zIsChecked6);
                        roomEffectSettingFragment.S6(FirebaseEventId.click_float_notifications, zIsChecked6);
                        return;
                    default:
                        compoundButton.getClass();
                        yh yhVar14 = roomEffectSettingFragment.a;
                        if (yhVar14 == null) {
                            Intrinsics.h("_binding");
                            throw null;
                        }
                        roomEffectSettingFragment.R6().setGiftComboTip(yhVar14.e.isChecked());
                        return;
                }
            }
        });
        yh yhVar8 = this.a;
        if (yhVar8 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        final int i5 = 4;
        yhVar8.g.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener(this) { // from class: xwa
            public final /* synthetic */ RoomEffectSettingFragment b;

            {
                this.b = this;
            }

            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                int i6 = i5;
                RoomEffectSettingFragment roomEffectSettingFragment = this.b;
                switch (i6) {
                    case 0:
                        compoundButton.getClass();
                        yh yhVar9 = roomEffectSettingFragment.a;
                        if (yhVar9 == null) {
                            Intrinsics.h("_binding");
                            throw null;
                        }
                        boolean zIsChecked = yhVar9.c.isChecked();
                        roomEffectSettingFragment.R6().setCoinReturnNotice(zIsChecked);
                        roomEffectSettingFragment.S6(FirebaseEventId.click_lucky_gift_notifications, zIsChecked);
                        return;
                    case 1:
                        compoundButton.getClass();
                        yh yhVar10 = roomEffectSettingFragment.a;
                        if (yhVar10 == null) {
                            Intrinsics.h("_binding");
                            throw null;
                        }
                        boolean zIsChecked2 = yhVar10.d.isChecked();
                        roomEffectSettingFragment.R6().setGiftAnnouncementNotice(zIsChecked2);
                        roomEffectSettingFragment.S6(FirebaseEventId.click_gift_announcement, zIsChecked2);
                        return;
                    case 2:
                        compoundButton.getClass();
                        yh yhVar11 = roomEffectSettingFragment.a;
                        if (yhVar11 == null) {
                            Intrinsics.h("_binding");
                            throw null;
                        }
                        boolean zIsChecked3 = yhVar11.h.isChecked();
                        roomEffectSettingFragment.R6().setRoomEntryInformationNotice(zIsChecked3);
                        roomEffectSettingFragment.S6(FirebaseEventId.click_room_entry_information, zIsChecked3);
                        return;
                    case 3:
                        compoundButton.getClass();
                        yh yhVar12 = roomEffectSettingFragment.a;
                        if (yhVar12 == null) {
                            Intrinsics.h("_binding");
                            throw null;
                        }
                        boolean zIsChecked4 = yhVar12.f.isChecked();
                        roomEffectSettingFragment.R6().setGiftEffectNotice(zIsChecked4);
                        roomEffectSettingFragment.S6(FirebaseEventId.click_gift_special_effects, zIsChecked4);
                        return;
                    case 4:
                        compoundButton.getClass();
                        yh yhVar13 = roomEffectSettingFragment.a;
                        if (yhVar13 == null) {
                            Intrinsics.h("_binding");
                            throw null;
                        }
                        boolean zIsChecked5 = yhVar13.g.isChecked();
                        roomEffectSettingFragment.R6().setPublicScreenNewsNotice(zIsChecked5);
                        roomEffectSettingFragment.S6(FirebaseEventId.click_game_notifications, zIsChecked5);
                        return;
                    case 5:
                        compoundButton.getClass();
                        yh yhVar14 = roomEffectSettingFragment.a;
                        if (yhVar14 == null) {
                            Intrinsics.h("_binding");
                            throw null;
                        }
                        boolean zIsChecked6 = yhVar14.i.isChecked();
                        roomEffectSettingFragment.R6().setRoomFloatShow(zIsChecked6);
                        roomEffectSettingFragment.S6(FirebaseEventId.click_float_notifications, zIsChecked6);
                        return;
                    default:
                        compoundButton.getClass();
                        yh yhVar15 = roomEffectSettingFragment.a;
                        if (yhVar15 == null) {
                            Intrinsics.h("_binding");
                            throw null;
                        }
                        roomEffectSettingFragment.R6().setGiftComboTip(yhVar15.e.isChecked());
                        return;
                }
            }
        });
        yh yhVar9 = this.a;
        if (yhVar9 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        final int i6 = 5;
        yhVar9.i.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener(this) { // from class: xwa
            public final /* synthetic */ RoomEffectSettingFragment b;

            {
                this.b = this;
            }

            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                int i7 = i6;
                RoomEffectSettingFragment roomEffectSettingFragment = this.b;
                switch (i7) {
                    case 0:
                        compoundButton.getClass();
                        yh yhVar10 = roomEffectSettingFragment.a;
                        if (yhVar10 == null) {
                            Intrinsics.h("_binding");
                            throw null;
                        }
                        boolean zIsChecked = yhVar10.c.isChecked();
                        roomEffectSettingFragment.R6().setCoinReturnNotice(zIsChecked);
                        roomEffectSettingFragment.S6(FirebaseEventId.click_lucky_gift_notifications, zIsChecked);
                        return;
                    case 1:
                        compoundButton.getClass();
                        yh yhVar11 = roomEffectSettingFragment.a;
                        if (yhVar11 == null) {
                            Intrinsics.h("_binding");
                            throw null;
                        }
                        boolean zIsChecked2 = yhVar11.d.isChecked();
                        roomEffectSettingFragment.R6().setGiftAnnouncementNotice(zIsChecked2);
                        roomEffectSettingFragment.S6(FirebaseEventId.click_gift_announcement, zIsChecked2);
                        return;
                    case 2:
                        compoundButton.getClass();
                        yh yhVar12 = roomEffectSettingFragment.a;
                        if (yhVar12 == null) {
                            Intrinsics.h("_binding");
                            throw null;
                        }
                        boolean zIsChecked3 = yhVar12.h.isChecked();
                        roomEffectSettingFragment.R6().setRoomEntryInformationNotice(zIsChecked3);
                        roomEffectSettingFragment.S6(FirebaseEventId.click_room_entry_information, zIsChecked3);
                        return;
                    case 3:
                        compoundButton.getClass();
                        yh yhVar13 = roomEffectSettingFragment.a;
                        if (yhVar13 == null) {
                            Intrinsics.h("_binding");
                            throw null;
                        }
                        boolean zIsChecked4 = yhVar13.f.isChecked();
                        roomEffectSettingFragment.R6().setGiftEffectNotice(zIsChecked4);
                        roomEffectSettingFragment.S6(FirebaseEventId.click_gift_special_effects, zIsChecked4);
                        return;
                    case 4:
                        compoundButton.getClass();
                        yh yhVar14 = roomEffectSettingFragment.a;
                        if (yhVar14 == null) {
                            Intrinsics.h("_binding");
                            throw null;
                        }
                        boolean zIsChecked5 = yhVar14.g.isChecked();
                        roomEffectSettingFragment.R6().setPublicScreenNewsNotice(zIsChecked5);
                        roomEffectSettingFragment.S6(FirebaseEventId.click_game_notifications, zIsChecked5);
                        return;
                    case 5:
                        compoundButton.getClass();
                        yh yhVar15 = roomEffectSettingFragment.a;
                        if (yhVar15 == null) {
                            Intrinsics.h("_binding");
                            throw null;
                        }
                        boolean zIsChecked6 = yhVar15.i.isChecked();
                        roomEffectSettingFragment.R6().setRoomFloatShow(zIsChecked6);
                        roomEffectSettingFragment.S6(FirebaseEventId.click_float_notifications, zIsChecked6);
                        return;
                    default:
                        compoundButton.getClass();
                        yh yhVar16 = roomEffectSettingFragment.a;
                        if (yhVar16 == null) {
                            Intrinsics.h("_binding");
                            throw null;
                        }
                        roomEffectSettingFragment.R6().setGiftComboTip(yhVar16.e.isChecked());
                        return;
                }
            }
        });
        yh yhVar10 = this.a;
        if (yhVar10 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        final int i7 = 6;
        yhVar10.e.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener(this) { // from class: xwa
            public final /* synthetic */ RoomEffectSettingFragment b;

            {
                this.b = this;
            }

            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                int i8 = i7;
                RoomEffectSettingFragment roomEffectSettingFragment = this.b;
                switch (i8) {
                    case 0:
                        compoundButton.getClass();
                        yh yhVar11 = roomEffectSettingFragment.a;
                        if (yhVar11 == null) {
                            Intrinsics.h("_binding");
                            throw null;
                        }
                        boolean zIsChecked = yhVar11.c.isChecked();
                        roomEffectSettingFragment.R6().setCoinReturnNotice(zIsChecked);
                        roomEffectSettingFragment.S6(FirebaseEventId.click_lucky_gift_notifications, zIsChecked);
                        return;
                    case 1:
                        compoundButton.getClass();
                        yh yhVar12 = roomEffectSettingFragment.a;
                        if (yhVar12 == null) {
                            Intrinsics.h("_binding");
                            throw null;
                        }
                        boolean zIsChecked2 = yhVar12.d.isChecked();
                        roomEffectSettingFragment.R6().setGiftAnnouncementNotice(zIsChecked2);
                        roomEffectSettingFragment.S6(FirebaseEventId.click_gift_announcement, zIsChecked2);
                        return;
                    case 2:
                        compoundButton.getClass();
                        yh yhVar13 = roomEffectSettingFragment.a;
                        if (yhVar13 == null) {
                            Intrinsics.h("_binding");
                            throw null;
                        }
                        boolean zIsChecked3 = yhVar13.h.isChecked();
                        roomEffectSettingFragment.R6().setRoomEntryInformationNotice(zIsChecked3);
                        roomEffectSettingFragment.S6(FirebaseEventId.click_room_entry_information, zIsChecked3);
                        return;
                    case 3:
                        compoundButton.getClass();
                        yh yhVar14 = roomEffectSettingFragment.a;
                        if (yhVar14 == null) {
                            Intrinsics.h("_binding");
                            throw null;
                        }
                        boolean zIsChecked4 = yhVar14.f.isChecked();
                        roomEffectSettingFragment.R6().setGiftEffectNotice(zIsChecked4);
                        roomEffectSettingFragment.S6(FirebaseEventId.click_gift_special_effects, zIsChecked4);
                        return;
                    case 4:
                        compoundButton.getClass();
                        yh yhVar15 = roomEffectSettingFragment.a;
                        if (yhVar15 == null) {
                            Intrinsics.h("_binding");
                            throw null;
                        }
                        boolean zIsChecked5 = yhVar15.g.isChecked();
                        roomEffectSettingFragment.R6().setPublicScreenNewsNotice(zIsChecked5);
                        roomEffectSettingFragment.S6(FirebaseEventId.click_game_notifications, zIsChecked5);
                        return;
                    case 5:
                        compoundButton.getClass();
                        yh yhVar16 = roomEffectSettingFragment.a;
                        if (yhVar16 == null) {
                            Intrinsics.h("_binding");
                            throw null;
                        }
                        boolean zIsChecked6 = yhVar16.i.isChecked();
                        roomEffectSettingFragment.R6().setRoomFloatShow(zIsChecked6);
                        roomEffectSettingFragment.S6(FirebaseEventId.click_float_notifications, zIsChecked6);
                        return;
                    default:
                        compoundButton.getClass();
                        yh yhVar17 = roomEffectSettingFragment.a;
                        if (yhVar17 == null) {
                            Intrinsics.h("_binding");
                            throw null;
                        }
                        roomEffectSettingFragment.R6().setGiftComboTip(yhVar17.e.isChecked());
                        return;
                }
            }
        });
    }

    @Override // defpackage.ki8
    public final void d5(boolean z) {
    }
}