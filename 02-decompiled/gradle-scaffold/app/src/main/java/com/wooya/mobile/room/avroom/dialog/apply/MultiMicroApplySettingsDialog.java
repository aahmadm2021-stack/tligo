package com.wooya.mobile.room.avroom.dialog.apply;

import com.wooya.mobile.R;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.databinding.DataBinderMapperImpl;
import com.tongdaxing.xchat_core.ext.WeakReferenceDelegate;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.room.bean.RoomInfo;
import com.wooya.mobile.base.fragment.BaseCustomDialogFragment;
import com.wooya.mobile.room.avroom.dialog.apply.MultiMicroApplySettingsDialog;
import com.wooya.mobile.room.avroom.fragment.video.VideoRoomMasterMultiDetailsFragment;
import defpackage.k47;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats), Host / Room Owner vs Audience
 * Domain Role Signals: MultiMicroApplySettingsDialog, MultiMicroApplySettingsDialogDelegate, multiMicroApplySettingsDialog
 * Key Role Branches:
 *   - L105 [Host / Master / Slave]: if ((multiMicroApplySettingsDialog.i != multiMicroApplySettingsDialog.h || multiMicroApplySettin
 *   - L108 [Host / Master / Slave]: if (multiMicroApplySettingsDialog.i != i) {
 */

public final class MultiMicroApplySettingsDialog extends BaseCustomDialogFragment {
    public k47 e;
    public boolean f;
    public boolean g;
    public static final /* synthetic */ kx6[] k = {new MutablePropertyReference1Impl(MultiMicroApplySettingsDialog.class, "_delegate", "get_delegate()Lcom/wooya/mobile/room/avroom/dialog/apply/MultiMicroApplySettingsDialogDelegate;", 0)};
    public static final c42 j = new c42(27);
    public final WeakReferenceDelegate d = new WeakReferenceDelegate();
    public int h = 4;
    public int i = 4;

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final void U6() {
        k47 k47Var = this.e;
        if (k47Var == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        k47Var.f.setOnClickListener(new View.OnClickListener() { // from class: ms8
            public final void onClick(View view) {
                c42 c42Var = MultiMicroApplySettingsDialog.j;
                this.a.dismiss();
            }
        });
        k47 k47Var2 = this.e;
        if (k47Var2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        k47Var2.b.setOnClickListener(new View.OnClickListener() { // from class: ns8
            public final void onClick(View view) {
                MultiMicroApplySettingsDialog multiMicroApplySettingsDialog = this.a;
                boolean z = multiMicroApplySettingsDialog.f;
                multiMicroApplySettingsDialog.f = !z;
                k47 k47Var3 = multiMicroApplySettingsDialog.e;
                if (k47Var3 != null) {
                    k47Var3.b.setImageResource(!z ? R.mipmap.ic_multi_free_micro_open : R.mipmap.ic_multi_free_micro_close);
                } else {
                    Intrinsics.h("_binding");
                    throw null;
                }
            }
        });
        k47 k47Var3 = this.e;
        if (k47Var3 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        k47Var3.c.setOnClickListener(new View.OnClickListener() { // from class: os8
            public final void onClick(View view) {
                c42 c42Var = MultiMicroApplySettingsDialog.j;
                this.a.V6(4);
            }
        });
        k47 k47Var4 = this.e;
        if (k47Var4 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        k47Var4.e.setOnClickListener(new View.OnClickListener() { // from class: ps8
            public final void onClick(View view) {
                c42 c42Var = MultiMicroApplySettingsDialog.j;
                this.a.V6(6);
            }
        });
        k47 k47Var5 = this.e;
        if (k47Var5 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        k47Var5.d.setOnClickListener(new View.OnClickListener() { // from class: qs8
            public final void onClick(View view) {
                c42 c42Var = MultiMicroApplySettingsDialog.j;
                this.a.V6(9);
            }
        });
        k47 k47Var6 = this.e;
        if (k47Var6 != null) {
            k47Var6.a.setOnClickListener(new View.OnClickListener() { // from class: rs8
                public final void onClick(View view) {
                    final VideoRoomMasterMultiDetailsFragment videoRoomMasterMultiDetailsFragment;
                    c42 c42Var = MultiMicroApplySettingsDialog.j;
                    MultiMicroApplySettingsDialog multiMicroApplySettingsDialog = this.a;
                    if ((multiMicroApplySettingsDialog.i != multiMicroApplySettingsDialog.h || multiMicroApplySettingsDialog.g != multiMicroApplySettingsDialog.f) && (videoRoomMasterMultiDetailsFragment = (VideoRoomMasterMultiDetailsFragment) multiMicroApplySettingsDialog.d.getValue(multiMicroApplySettingsDialog, MultiMicroApplySettingsDialog.k[0])) != null) {
                        final int i = multiMicroApplySettingsDialog.h;
                        final boolean z = multiMicroApplySettingsDialog.f;
                        if (multiMicroApplySettingsDialog.i != i) { // [ROLE: Host / Master / Slave]
                            jm3 dialogManager = videoRoomMasterMultiDetailsFragment.getDialogManager();
                            if (dialogManager != null) {
                                dialogManager.m(videoRoomMasterMultiDetailsFragment.getString(R.string.changed_multi_seats_count_tips, new Object[]{Integer.valueOf(i)}), false, new hm3() { // from class: o6e
                                    public final void onOk() {
                                        int i2 = VideoRoomMasterMultiDetailsFragment.v1;
                                        VideoRoomMasterMultiDetailsFragment videoRoomMasterMultiDetailsFragment2 = videoRoomMasterMultiDetailsFragment;
                                        jm3 dialogManager2 = videoRoomMasterMultiDetailsFragment2.getDialogManager();
                                        if (dialogManager2 != null) {
                                            dialogManager2.p();
                                        }
                                        videoRoomMasterMultiDetailsFragment2.getMvpPresenter().F(i, z);
                                    }
                                });
                            }
                        } else {
                            jm3 dialogManager2 = videoRoomMasterMultiDetailsFragment.getDialogManager();
                            if (dialogManager2 != null) {
                                dialogManager2.p();
                            }
                            videoRoomMasterMultiDetailsFragment.getMvpPresenter().F(i, z);
                        }
                    }
                    multiMicroApplySettingsDialog.dismiss();
                }
            });
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }

    public final void V6(int i) {
        if (this.h == i) {
            return;
        }
        this.h = i;
        if (i == 4) {
            X6();
        } else if (i == 6) {
            X6();
        } else {
            if (i != 9) {
                return;
            }
            X6();
        }
    }

    public final void W6(AppCompatImageView appCompatImageView, AppCompatTextView appCompatTextView, int i) {
        if (appCompatImageView != null) {
            appCompatImageView.setClickable(false);
        }
        if (appCompatImageView != null) {
            appCompatImageView.setImageResource(i);
        }
        if (appCompatTextView != null) {
            appCompatTextView.setTextColor(requireContext().getColor(R.color.color_ffd6d6d6));
        }
    }

    public final void X6() {
        int i = this.i;
        if (i != 4) {
            if (i == 6) {
                k47 k47Var = this.e;
                if (k47Var == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                k47Var.d.setImageResource(this.h == 9 ? R.mipmap.ic_multi_micro_seat_nine_select : R.mipmap.ic_multi_micro_seat_nine_normal);
                k47 k47Var2 = this.e;
                if (k47Var2 != null) {
                    k47Var2.h.setTextColor(requireContext().getColor(this.h == 9 ? R.color.color_ffff9fab : R.color.color_ffb1b1b1));
                    return;
                } else {
                    Intrinsics.h("_binding");
                    throw null;
                }
            }
            return;
        }
        k47 k47Var3 = this.e;
        if (k47Var3 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        k47Var3.e.setImageResource(this.h == 6 ? R.mipmap.ic_multi_micro_seat_six_select : R.mipmap.ic_multi_micro_seat_six_normal);
        k47 k47Var4 = this.e;
        if (k47Var4 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        k47Var4.i.setTextColor(requireContext().getColor(this.h == 6 ? R.color.color_ffff9fab : R.color.color_ffb1b1b1));
        k47 k47Var5 = this.e;
        if (k47Var5 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        k47Var5.d.setImageResource(this.h == 9 ? R.mipmap.ic_multi_micro_seat_nine_select : R.mipmap.ic_multi_micro_seat_nine_normal);
        k47 k47Var6 = this.e;
        if (k47Var6 != null) {
            k47Var6.h.setTextColor(requireContext().getColor(this.h == 9 ? R.color.color_ffff9fab : R.color.color_ffb1b1b1));
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final void initiate() {
        RoomInfo currentRoomInfo = AvRoomDataManager.get().getCurrentRoomInfo();
        if (currentRoomInfo == null) {
            dismiss();
            return;
        }
        boolean zIsFreeMicroState = currentRoomInfo.isFreeMicroState();
        this.g = zIsFreeMicroState;
        this.f = zIsFreeMicroState;
        k47 k47Var = this.e;
        if (k47Var == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        k47Var.b.setImageResource(zIsFreeMicroState ? R.mipmap.ic_multi_free_micro_open : R.mipmap.ic_multi_free_micro_close);
        this.h = currentRoomInfo.getSeats();
        this.i = currentRoomInfo.getSeats();
        int seats = currentRoomInfo.getSeats();
        if (seats == 4) {
            k47 k47Var2 = this.e;
            if (k47Var2 != null) {
                W6(k47Var2.c, k47Var2.g, R.mipmap.ic_multi_micro_seat_four_invalid);
                return;
            } else {
                Intrinsics.h("_binding");
                throw null;
            }
        }
        if (seats == 6) {
            k47 k47Var3 = this.e;
            if (k47Var3 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            W6(k47Var3.c, k47Var3.g, R.mipmap.ic_multi_micro_seat_four_invalid);
            k47 k47Var4 = this.e;
            if (k47Var4 != null) {
                W6(k47Var4.e, k47Var4.i, R.mipmap.ic_multi_micro_seat_six_invalid);
                return;
            } else {
                Intrinsics.h("_binding");
                throw null;
            }
        }
        if (seats != 9) {
            return;
        }
        k47 k47Var5 = this.e;
        if (k47Var5 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        W6(k47Var5.c, k47Var5.g, R.mipmap.ic_multi_micro_seat_four_invalid);
        k47 k47Var6 = this.e;
        if (k47Var6 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        W6(k47Var6.e, k47Var6.i, R.mipmap.ic_multi_micro_seat_six_invalid);
        k47 k47Var7 = this.e;
        if (k47Var7 != null) {
            W6(k47Var7.d, k47Var7.h, R.mipmap.ic_multi_micro_seat_nine_invalid);
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final View onBindView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        int i = k47.j;
        DataBinderMapperImpl dataBinderMapperImpl = r23.a;
        k47 k47Var = (k47) hbe.inflateInternal(layoutInflater, R.layout.layout_dialog_multi_micro_settings, viewGroup, false, (Object) null);
        k47Var.getClass();
        this.e = k47Var;
        View root = k47Var.getRoot();
        root.getClass();
        return root;
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final int setContentLayout() {
        return R.layout.layout_dialog_multi_micro_settings;
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment, com.wooya.mobile.base.fragment.BaseDialogFragment
    public final int setGravity() {
        return 80;
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final boolean setOnTouchOutSideCancel() {
        return true;
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final void setWindowLayout(Window window) {
        window.setLayout(-1, -2);
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final void S6(View view) {
    }
}