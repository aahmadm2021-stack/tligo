package com.wooya.mobile.room.avroom.activity;

import com.wooya.mobile.R;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.CompoundButton;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.a0;
import com.jph.takephoto.app.TakePhotoFragmentDialog;
import com.juxiao.androidx.widget.AppToolBar;
import com.kyleduo.switchbutton.SwitchButton;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.tongdaxing.xchat_core.initial.ClientConfigure;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.room.bean.RoomInfo;
import com.tongdaxing.xchat_core.room.im.IMRoomLevelUpBean;
import com.tongdaxing.xchat_core.room.presenter.RoomSettingsPresenter;
import com.tongdaxing.xchat_core.room.view.IRoomSettingView;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.tongdaxing.xchat_core.statistic.FirebaseEventId;
import com.tongdaxing.xchat_core.user.bean.user.UserInfo;
import com.tongdaxing.xchat_core.user.core.user.IUserCore;
import com.tongdaxing.xchat_core.utils.FirebaseStatisticManager;
import com.tongdaxing.xchat_framework.util.util.SingleToastUtil;
import com.wooya.mobile.base.activity.BaseActivity;
import com.wooya.mobile.room.avroom.activity.AudioRoomBlackListActivity;
import com.wooya.mobile.room.avroom.activity.RoomManagerListActivity;
import com.wooya.mobile.room.avroom.activity.RoomPlayTipActivity;
import com.wooya.mobile.room.avroom.activity.RoomSelectMicBgActivity;
import com.wooya.mobile.room.avroom.activity.RoomSettingsActivity;
import com.wooya.mobile.room.avroom.dialog.check.RoomExceptionUserDialog;
import com.wooya.mobile.room.avroom.dialog.room.RoomCoverChangeDialog;
import com.wooya.mobile.room.partymode.dialog.PartyModeSelectDialog;
import com.wooya.mobile.ui.me.shopping.activity.RoomBgStoreActivity;
import defpackage.d2b;
import defpackage.ki8;
import defpackage.p2b;
import defpackage.uh;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@ev2(RoomSettingsPresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Moderator / Ban / Blacklist Control
 * Detected Roles: Host / Room Owner vs Audience, Room Moderator / Banned / Blacklisted
 * Domain Role Signals: isRoomOwner, RoomManagerListActivity
 * Key Role Branches:
 *   - L273 [Host / Master / Slave]: if (AvRoomDataManager.get().isRoomOwner()) {
 */
public final class RoomSettingsActivity extends BaseActivity<IRoomSettingView, RoomSettingsPresenter> implements IRoomSettingView, ki8 {
    public static final /* synthetic */ int n = 0;
    public ug d;
    public uh e;
    public RoomInfo f;
    public int j;
    public boolean k;
    public String m;
    public String g = UiStateKt.toastDefault;
    public String h = UiStateKt.toastDefault;
    public int i = -1;
    public int l = 9;

    public RoomSettingsActivity() {
        RoomInfo currentRoomInfo = AvRoomDataManager.get().getCurrentRoomInfo();
        this.m = currentRoomInfo != null ? currentRoomInfo.getAvatar() : null;
    }

    @Override // com.wooya.mobile.base.activity.BaseActivity
    public final void X0(String str, String str2) {
        str.getClass();
        if (Intrinsics.b(str2, "avatarUpload")) {
            this.m = str;
            uh uhVar = this.e;
            if (uhVar != null) {
                com.tongdaxing.erban.libcommon.glide.a.g(uhVar.g, str, false, 0, 6);
            } else {
                Intrinsics.h("_binding");
                throw null;
            }
        }
    }

    @Override // defpackage.ki8
    public final void d5(boolean z) {
        int i = z ? 9 : 13;
        this.l = i;
        uh uhVar = this.e;
        if (uhVar != null) {
            uhVar.D.setText(String.valueOf(i - 1));
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }

    @Override // com.wooya.mobile.base.activity.BaseActivity
    public final String o1() {
        return "avatarUpload";
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:67:0x0102  */
    public final void onCreate(Bundle bundle) {
        String backPic;
        boolean z;
        boolean z2;
        String str;
        CharSequence title;
        int iIntValue;
        Integer intOrNull;
        super.onCreate(bundle);
        uh uhVarInflate = uh.inflate(getLayoutInflater());
        uhVarInflate.getClass();
        this.e = uhVarInflate;
        setContentView(uhVarInflate.getRoot());
        final int i = 0;
        this.j = getIntent().getIntExtra("roomLevel", 0);
        RoomInfo currentRoomInfo = AvRoomDataManager.get().getCurrentRoomInfo();
        this.f = currentRoomInfo;
        final int i2 = 1;
        this.i = currentRoomInfo != null ? currentRoomInfo.getGiftEffectSwitch() : 1;
        RoomInfo roomInfo = this.f;
        this.l = roomInfo != null ? roomInfo.getSeats() : 9;
        RoomInfo roomInfo2 = this.f;
        CharSequence charSequence = UiStateKt.toastDefault;
        if (roomInfo2 == null || (backPic = roomInfo2.getBackPic()) == null) {
            backPic = UiStateKt.toastDefault;
        }
        this.g = backPic;
        uh uhVar = this.e;
        if (uhVar == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        CommonViewExtKt.visible(uhVar.p, AvRoomDataManager.get().isRoomOwner()); // [ROLE-UI: Host/Master/Slave UI]
        uh uhVar2 = this.e;
        if (uhVar2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        uhVar2.A.setChecked(this.i == 0);
        uh uhVar3 = this.e;
        if (uhVar3 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        SwitchButton switchButton = uhVar3.w;
        RoomInfo roomInfo3 = this.f;
        switchButton.setChecked(roomInfo3 != null ? roomInfo3.isOpenedPublicChatSwitch() : false);
        uh uhVar4 = this.e;
        if (uhVar4 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        SwitchButton switchButton2 = uhVar4.v;
        RoomInfo roomInfo4 = this.f;
        if (roomInfo4 != null ? roomInfo4.isOpenedPublicChatPicSwitch() : false) {
            RoomInfo roomInfo5 = this.f;
            if (roomInfo5 != null ? roomInfo5.isOpenedPublicChatSwitch() : false) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        switchButton2.setChecked(z);
        uh uhVar5 = this.e;
        if (uhVar5 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        SwitchButton switchButton3 = uhVar5.z;
        RoomInfo roomInfo6 = this.f;
        switchButton3.setChecked(!(roomInfo6 != null ? roomInfo6.isScreenRecordingEnabled() : true));
        boolean zIsRoomOwner = AvRoomDataManager.get().isRoomOwner();
        UserInfo cacheLoginUserInfo = fo2.c(IUserCore.class).getCacheLoginUserInfo();
        int i3 = cacheLoginUserInfo != null ? cacheLoginUserInfo.charmLevel : 0;
        ClientConfigure clientConfigure = DemoCache.readClientConfigure();
        String screenRecordingConf = clientConfigure != null ? clientConfigure.getScreenRecordingConf() : null;
        if (zIsRoomOwner) {
            if (screenRecordingConf == null || (intOrNull = StringsKt.toIntOrNull(screenRecordingConf)) == null) {
                iIntValue = 20;
            } else {
                iIntValue = intOrNull.intValue();
                if (iIntValue < 0) {
                    iIntValue = 0;
                }
            }
            if (i3 >= iIntValue) {
                z2 = true;
            } else {
                z2 = false;
            }
        } else {
            z2 = false;
        }
        this.k = z2;
        uh uhVar6 = this.e;
        if (uhVar6 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        CommonViewExtKt.visible(uhVar6.o, z2);
        uh uhVar7 = this.e;
        if (uhVar7 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        CommonViewExtKt.visible(uhVar7.m, this.k);
        uh uhVar8 = this.e;
        if (uhVar8 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        uhVar8.n.setOnClickListener(new View.OnClickListener() { // from class: n2b
            public final void onClick(View view) {
                RoomSettingsActivity roomSettingsActivity = this.a;
                uh uhVar9 = roomSettingsActivity.e;
                if (uhVar9 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                if (!uhVar9.w.isChecked()) {
                    SingleToastUtil.showToast(R.string.room_open_screen_image_tip2);
                    return;
                }
                uh uhVar10 = roomSettingsActivity.e;
                if (uhVar10 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                SwitchButton switchButton4 = uhVar10.v;
                switchButton4.setChecked(!switchButton4.isChecked());
            }
        });
        uh uhVar9 = this.e;
        if (uhVar9 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        SwitchButton switchButton4 = uhVar9.x;
        RoomInfo roomInfo7 = this.f;
        switchButton4.setChecked(roomInfo7 != null ? roomInfo7.isUnBlockGiftMsg() : false);
        uh uhVar10 = this.e;
        if (uhVar10 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        AppCompatEditText appCompatEditText = uhVar10.r;
        RoomInfo roomInfo8 = this.f;
        if (roomInfo8 == null || (str = roomInfo8.roomPwd) == null) {
            str = UiStateKt.toastDefault;
        }
        appCompatEditText.setText(str);
        uh uhVar11 = this.e;
        if (uhVar11 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        AppCompatEditText appCompatEditText2 = uhVar11.q;
        RoomInfo roomInfo9 = this.f;
        if (roomInfo9 != null && (title = roomInfo9.getTitle()) != null) {
            charSequence = title;
        }
        appCompatEditText2.setText(charSequence);
        uh uhVar12 = this.e;
        if (uhVar12 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        uhVar12.D.setText(getString(R.string.room_mode_1));
        if (AvRoomDataManager.get().isRoomOwner()) { // [ROLE: Host / Master / Slave]
            uh uhVar13 = this.e;
            if (uhVar13 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            CommonViewExtKt.setVisible(uhVar13.f);
            uh uhVar14 = this.e;
            if (uhVar14 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            CommonViewExtKt.setVisible(uhVar14.l);
            uh uhVar15 = this.e;
            if (uhVar15 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            CommonViewExtKt.setVisible(uhVar15.e);
            uh uhVar16 = this.e;
            if (uhVar16 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            CommonViewExtKt.setVisible(uhVar16.j);
            uh uhVar17 = this.e;
            if (uhVar17 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            CommonViewExtKt.setVisible(uhVar17.d);
            uh uhVar18 = this.e;
            if (uhVar18 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            CommonViewExtKt.setVisible(uhVar18.h);
            uh uhVar19 = this.e;
            if (uhVar19 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            com.tongdaxing.erban.libcommon.glide.a.g(uhVar19.g, this.m, false, 0, 6);
        }
        List list = com.wooya.mobile.room.partymode.a.a;
        uh uhVar20 = this.e;
        if (uhVar20 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        AppCompatTextView appCompatTextView = uhVar20.D;
        RoomInfo roomInfo10 = this.f;
        int roomMode = roomInfo10 != null ? roomInfo10.getRoomMode() : 1;
        RoomInfo roomInfo11 = this.f;
        com.wooya.mobile.room.partymode.a.i(appCompatTextView, roomMode, roomInfo11 != null ? roomInfo11.getSubMode() : 1);
        uh uhVar21 = this.e;
        if (uhVar21 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        uhVar21.w.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener(this) { // from class: o2b
            public final /* synthetic */ RoomSettingsActivity b;

            {
                this.b = this;
            }

            public final void onCheckedChanged(CompoundButton compoundButton, boolean z3) {
                int i4 = i;
                RoomSettingsActivity roomSettingsActivity = this.b;
                switch (i4) {
                    case 0:
                        int i5 = RoomSettingsActivity.n;
                        compoundButton.getClass();
                        uh uhVar22 = roomSettingsActivity.e;
                        if (uhVar22 == null) {
                            Intrinsics.h("_binding");
                            throw null;
                        }
                        uhVar22.v.setChecked(z3);
                        uh uhVar23 = roomSettingsActivity.e;
                        if (uhVar23 != null) {
                            uhVar23.v.setEnabled(z3);
                            return;
                        } else {
                            Intrinsics.h("_binding");
                            throw null;
                        }
                    default:
                        int i6 = RoomSettingsActivity.n;
                        compoundButton.getClass();
                        roomSettingsActivity.i = !z3 ? 1 : 0;
                        return;
                }
            }
        });
        uh uhVar22 = this.e;
        if (uhVar22 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        uhVar22.A.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener(this) { // from class: o2b
            public final /* synthetic */ RoomSettingsActivity b;

            {
                this.b = this;
            }

            public final void onCheckedChanged(CompoundButton compoundButton, boolean z3) {
                int i4 = i2;
                RoomSettingsActivity roomSettingsActivity = this.b;
                switch (i4) {
                    case 0:
                        int i5 = RoomSettingsActivity.n;
                        compoundButton.getClass();
                        uh uhVar23 = roomSettingsActivity.e;
                        if (uhVar23 == null) {
                            Intrinsics.h("_binding");
                            throw null;
                        }
                        uhVar23.v.setChecked(z3);
                        uh uhVar24 = roomSettingsActivity.e;
                        if (uhVar24 != null) {
                            uhVar24.v.setEnabled(z3);
                            return;
                        } else {
                            Intrinsics.h("_binding");
                            throw null;
                        }
                    default:
                        int i6 = RoomSettingsActivity.n;
                        compoundButton.getClass();
                        roomSettingsActivity.i = !z3 ? 1 : 0;
                        return;
                }
            }
        });
        uh uhVar23 = this.e;
        if (uhVar23 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        uhVar23.x.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: f2b
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z3) {
                switch (i) {
                    case 0:
                        int i4 = RoomSettingsActivity.n;
                        compoundButton.getClass();
                        wt6.F("onSetListener", "sbBlockGiftMsg -- isChecked : " + z3, new long[]{701});
                        break;
                    default:
                        int i5 = RoomSettingsActivity.n;
                        compoundButton.getClass();
                        break;
                }
            }
        });
        uh uhVar24 = this.e;
        if (uhVar24 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        uhVar24.u.setOnClickListener(new View.OnClickListener() { // from class: g2b
            public final void onClick(View view) {
                int i4 = RoomSettingsActivity.n;
                RoomSettingsActivity roomSettingsActivity = this.a;
                roomSettingsActivity.startActivity(new Intent(roomSettingsActivity, RoomPlayTipActivity.class));
            }
        });
        uh uhVar25 = this.e;
        if (uhVar25 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        uhVar25.p.setOnClickListener(new View.OnClickListener() { // from class: h2b
            public final void onClick(View view) {
                int i4 = RoomSettingsActivity.n;
                RoomSettingsActivity roomSettingsActivity = this.a;
                roomSettingsActivity.startActivity(new Intent(roomSettingsActivity, RoomManagerListActivity.class));
            }
        });
        uh uhVar26 = this.e;
        if (uhVar26 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        uhVar26.b.setOnClickListener(new View.OnClickListener() { // from class: i2b
            public final void onClick(View view) {
                RoomSettingsActivity roomSettingsActivity = this.a;
                RoomInfo roomInfo12 = roomSettingsActivity.f;
                if (roomInfo12 != null) {
                    long roomId = roomInfo12.getRoomId();
                    Intent intent = new Intent(roomSettingsActivity, AudioRoomBlackListActivity.class);
                    intent.putExtra("roomId", roomId);
                    roomSettingsActivity.startActivity(intent);
                }
            }
        });
        uh uhVar27 = this.e;
        if (uhVar27 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        uhVar27.a.setOnClickListener(new View.OnClickListener() { // from class: j2b
            public final void onClick(View view) {
                RoomSettingsActivity roomSettingsActivity = this.a;
                RoomInfo roomInfo12 = roomSettingsActivity.f;
                switch (roomInfo12 != null ? roomInfo12.getRoomMode() : 1) {
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                    case 8:
                        SingleToastUtil.showToast(R.string.room_mode_cannot_change_bg_tip);
                        return;
                    default:
                        ug ugVar = roomSettingsActivity.d;
                        if (ugVar == null) {
                            Intrinsics.h("launcher");
                            throw null;
                        }
                        RoomInfo currentRoomInfo2 = AvRoomDataManager.get().getCurrentRoomInfo();
                        String backPic2 = currentRoomInfo2 != null ? currentRoomInfo2.getBackPic() : null;
                        Intent intent = new Intent(roomSettingsActivity, RoomBgStoreActivity.class);
                        intent.putExtra("selectBgId", backPic2);
                        ugVar.a(intent);
                        return;
                }
            }
        });
        uh uhVar28 = this.e;
        if (uhVar28 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        uhVar28.B.setOnRightTitleClickListener(new d2b(this, i2));
        uh uhVar29 = this.e;
        if (uhVar29 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        uhVar29.f.setOnClickListener(new View.OnClickListener() { // from class: k2b
            public final void onClick(View view) {
                int i4 = RoomSettingsActivity.n;
                if (!AvRoomDataManager.get().isCanChangeRoomMode()) {
                    SingleToastUtil.showToast(R.string.room_audio_pk_cant_change_mode);
                    return;
                }
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Click_to_select_room_mode_1540);
                RoomSettingsActivity roomSettingsActivity = this.a;
                RoomInfo roomInfo12 = roomSettingsActivity.f;
                long roomId = roomInfo12 != null ? roomInfo12.getRoomId() : -1L;
                RoomInfo roomInfo13 = roomSettingsActivity.f;
                int roomMode2 = roomInfo13 != null ? roomInfo13.getRoomMode() : 1;
                RoomInfo roomInfo14 = roomSettingsActivity.f;
                int micNum = roomInfo14 != null ? roomInfo14.getMicNum() : 1;
                PartyModeSelectDialog partyModeSelectDialog = new PartyModeSelectDialog();
                Bundle bundleG = gs7.g(roomMode2, "roomId", "roomModeId", roomId);
                bundleG.putInt("roomSeat", micNum);
                partyModeSelectDialog.setArguments(bundleG);
                roomSettingsActivity.showDialogFragment(partyModeSelectDialog);
            }
        });
        uh uhVar30 = this.e;
        if (uhVar30 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        uhVar30.t.setOnClickListener(new View.OnClickListener() { // from class: l2b
            public final void onClick(View view) {
                RoomSettingsActivity roomSettingsActivity = this.a;
                RoomInfo roomInfo12 = roomSettingsActivity.f;
                if (roomInfo12 != null) {
                    roomSettingsActivity.getDialogManager().p();
                    roomSettingsActivity.getMvpPresenter().queryIllegal(roomInfo12.getRoomId());
                }
            }
        });
        uh uhVar31 = this.e;
        if (uhVar31 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        uhVar31.c.setOnClickListener(new View.OnClickListener() { // from class: m2b
            public final void onClick(View view) {
                RoomSettingsActivity roomSettingsActivity = this.a;
                RoomInfo roomInfo12 = roomSettingsActivity.f;
                if ((roomInfo12 != null ? roomInfo12.getRoomMode() : 1) != 1) {
                    SingleToastUtil.showToast(R.string.room_mode_cannot_mic_bg_tip);
                    return;
                }
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Click_to_switch_wheat_position_style_1510);
                int i4 = roomSettingsActivity.j;
                Intent intent = new Intent(roomSettingsActivity, RoomSelectMicBgActivity.class);
                intent.putExtra("roomLevel", i4);
                roomSettingsActivity.startActivity(intent);
            }
        });
        RoomInfo roomInfo12 = AvRoomDataManager.get().getRoomInfo();
        int i4 = 2;
        if (roomInfo12 != null) {
            int robotSwitch = roomInfo12.getRobotSwitch();
            uh uhVar32 = this.e;
            if (robotSwitch == 0) {
                if (uhVar32 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                uhVar32.y.setEnabled(false);
                uh uhVar33 = this.e;
                if (uhVar33 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                uhVar33.s.setOnClickListener(new p2b());
            } else {
                if (uhVar32 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                uhVar32.y.setChecked(roomInfo12.getRobotSwitch() == 2);
                uh uhVar34 = this.e;
                if (uhVar34 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                uhVar34.y.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: f2b
                    public final void onCheckedChanged(CompoundButton compoundButton, boolean z3) {
                        switch (i2) {
                            case 0:
                                int i5 = RoomSettingsActivity.n;
                                compoundButton.getClass();
                                wt6.F("onSetListener", "sbBlockGiftMsg -- isChecked : " + z3, new long[]{701});
                                break;
                            default:
                                int i6 = RoomSettingsActivity.n;
                                compoundButton.getClass();
                                break;
                        }
                    }
                });
            }
        }
        uh uhVar35 = this.e;
        if (uhVar35 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        AppToolBar appToolBar = uhVar35.B;
        appToolBar.getClass();
        back(appToolBar);
        uh uhVar36 = this.e;
        if (uhVar36 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        uhVar36.e.setOnClickListener(new View.OnClickListener() { // from class: q2b
            public final void onClick(View view) {
                int i5 = RoomSettingsActivity.n;
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Voice_room_clean_charm_value_1740);
                RoomSettingsActivity roomSettingsActivity = this.a;
                roomSettingsActivity.getDialogManager().k(UiStateKt.toastDefault, roomSettingsActivity.getString(R.string.room_mic_charm_tip1), roomSettingsActivity.getString(R.string.ensure), roomSettingsActivity.getString(R.string.cancel), roomSettingsActivity.getString(R.string.room_mic_charm_tip2), true, new d2b(roomSettingsActivity, 3));
            }
        });
        uh uhVar37 = this.e;
        if (uhVar37 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        uhVar37.d.setOnClickListener(new View.OnClickListener() { // from class: r2b
            public final void onClick(View view) {
                int i5 = RoomSettingsActivity.n;
                RoomSettingsActivity roomSettingsActivity = this.a;
                roomSettingsActivity.checkPermissionAndStartTakePhoto(new xt0(roomSettingsActivity, 0));
            }
        });
        uh uhVar38 = this.e;
        if (uhVar38 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        uhVar38.g.setOnClickListener(new View.OnClickListener() { // from class: e2b
            public final void onClick(View view) {
                int i5 = RoomSettingsActivity.n;
                int i6 = RoomCoverChangeDialog.g;
                RoomSettingsActivity roomSettingsActivity = this.a;
                String str2 = roomSettingsActivity.m;
                UserInfo cacheLoginUserInfo2 = fo2.c(IUserCore.class).getCacheLoginUserInfo();
                String str3 = cacheLoginUserInfo2 != null ? cacheLoginUserInfo2.nick : null;
                uh uhVar39 = roomSettingsActivity.e;
                if (uhVar39 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                TakePhotoFragmentDialog takePhotoFragmentDialogH = dl6.H(str2, str3, String.valueOf(uhVar39.q.getText()));
                a0 supportFragmentManager = roomSettingsActivity.getSupportFragmentManager();
                supportFragmentManager.getClass();
                takePhotoFragmentDialogH.show(supportFragmentManager, "RoomCoverChangeDialog");
            }
        });
        getSupportFragmentManager().g0("PartyModeSelectDialog_RESULT_SAVE", this, new d2b(this, i));
        a0 supportFragmentManager = getSupportFragmentManager();
        int i5 = RoomCoverChangeDialog.g;
        supportFragmentManager.g0("RoomCoverChangeDialog_RESULT", this, new d2b(this, i4));
        this.d = registerForActivityResult(new tg(1), new d2b(this, 4));
    }

    public final void onResume() {
        super/*com.wooya.mobile.base.activity.BaseMvpActivity*/.onResume();
        RoomInfo roomInfo = this.f;
        if (roomInfo != null) {
            getMvpPresenter().getRoomLevelInfo(roomInfo.getRoomId());
        }
    }

    @Override // com.tongdaxing.xchat_core.room.view.IRoomSettingView
    public final void queryIllegalSuccess(List list) {
        super.queryIllegalSuccess(list);
        if (list == null || list.isEmpty()) {
            toast(R.string.room_anomaly_no_exception);
            return;
        }
        RoomInfo roomInfo = this.f;
        if (roomInfo != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(list);
            long roomId = roomInfo.getRoomId();
            RoomExceptionUserDialog roomExceptionUserDialog = new RoomExceptionUserDialog();
            Bundle bundle = new Bundle();
            bundle.putLong("bundle_room_id", roomId);
            bundle.putParcelableArrayList("bundle_users", arrayList);
            roomExceptionUserDialog.setArguments(bundle);
            showDialogFragment(roomExceptionUserDialog);
        }
    }

    @Override // com.tongdaxing.xchat_core.room.view.IRoomSettingView
    public final void updateRoomLevelInfo(IMRoomLevelUpBean iMRoomLevelUpBean) {
        if (iMRoomLevelUpBean == null) {
            return;
        }
        uh uhVar = this.e;
        if (uhVar == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        uhVar.C.setText(iMRoomLevelUpBean.curMangerCount + "/" + iMRoomLevelUpBean.roomMangerCountLimit);
    }

    @Override // com.wooya.mobile.base.activity.BaseActivity
    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}