package com.wooya.mobile.room.avroom.dialog.more;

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
import android.widget.FrameLayout;
import androidx.compose.ui.platform.ComposeView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.wooya.mobile.base.fragment.BaseBottomSheetDialogFragment;
import com.wooya.mobile.room.avroom.dialog.more.RoomFunctionDialog;
import defpackage.dz7;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.a;
import kotlin.jvm.functions.Function0;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Moderator / Ban / Blacklist Control
 * Detected Roles: Host / Room Owner vs Audience, Room Moderator / Banned / Blacklisted
 * Domain Role Signals: onMic, isRoomOwner, isManager
 * Key Role Branches:
 *   - L118 [Host / Master / Slave]: if (AvRoomDataManager.get().isRoomOwner()) {
 *   - L127 [Host / Master / Slave]: if (AvRoomDataManager.get().isRoomOwner()) {
 */

public final class RoomFunctionDialog extends BaseBottomSheetDialogFragment {
    public int c = -1;
    public final ta7 d;
    public final ta7 e;
    public final ta7 f;

    public RoomFunctionDialog() {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        final int i = 0;
        this.d = a.a(lazyThreadSafetyMode, new Function0(this) { // from class: txa
            public final /* synthetic */ RoomFunctionDialog b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i2 = i;
                RoomFunctionDialog roomFunctionDialog = this.b;
                switch (i2) {
                    case 0:
                        Bundle arguments = roomFunctionDialog.getArguments();
                        return Integer.valueOf(arguments != null ? arguments.getInt("roomType", 0) : 0);
                    case 1:
                        Bundle arguments2 = roomFunctionDialog.getArguments();
                        return Boolean.valueOf(arguments2 != null ? arguments2.getBoolean("onMic", false) : false);
                    default:
                        Bundle arguments3 = roomFunctionDialog.getArguments();
                        return Boolean.valueOf(arguments3 != null ? arguments3.getBoolean("isManager", false) : false);
                }
            }
        });
        final int i2 = 1;
        this.e = a.a(lazyThreadSafetyMode, new Function0(this) { // from class: txa
            public final /* synthetic */ RoomFunctionDialog b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i3 = i2;
                RoomFunctionDialog roomFunctionDialog = this.b;
                switch (i3) {
                    case 0:
                        Bundle arguments = roomFunctionDialog.getArguments();
                        return Integer.valueOf(arguments != null ? arguments.getInt("roomType", 0) : 0);
                    case 1:
                        Bundle arguments2 = roomFunctionDialog.getArguments();
                        return Boolean.valueOf(arguments2 != null ? arguments2.getBoolean("onMic", false) : false);
                    default:
                        Bundle arguments3 = roomFunctionDialog.getArguments();
                        return Boolean.valueOf(arguments3 != null ? arguments3.getBoolean("isManager", false) : false);
                }
            }
        });
        final int i3 = 2;
        this.f = a.a(lazyThreadSafetyMode, new Function0(this) { // from class: txa
            public final /* synthetic */ RoomFunctionDialog b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i4 = i3;
                RoomFunctionDialog roomFunctionDialog = this.b;
                switch (i4) {
                    case 0:
                        Bundle arguments = roomFunctionDialog.getArguments();
                        return Integer.valueOf(arguments != null ? arguments.getInt("roomType", 0) : 0);
                    case 1:
                        Bundle arguments2 = roomFunctionDialog.getArguments();
                        return Boolean.valueOf(arguments2 != null ? arguments2.getBoolean("onMic", false) : false);
                    default:
                        Bundle arguments3 = roomFunctionDialog.getArguments();
                        return Boolean.valueOf(arguments3 != null ? arguments3.getBoolean("isManager", false) : false);
                }
            }
        });
    }

    public final int getTheme() {
        return R.style.TransparentBottomSheetDialogTheme;
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i;
        layoutInflater.getClass();
        int iIntValue = ((Number) this.d.getValue()).intValue();
        boolean zBooleanValue = ((Boolean) this.e.getValue()).booleanValue();
        if (AvRoomDataManager.get().isAudioRoom(iIntValue)) {
            if (AvRoomDataManager.get().isRoomOwner()) { // [ROLE: Host / Master / Slave]
                i = 0;
            } else {
                i = AvRoomDataManager.get().isRoomAdmin() ? 1 : 2;
            }
            this.c = i;
        } else if (AvRoomDataManager.get().isGameRoom(iIntValue)) {
            this.c = 3;
        } else if (AvRoomDataManager.get().isSoloVideoRoom(iIntValue)) {
            if (AvRoomDataManager.get().isRoomOwner()) { // [ROLE: Host / Master / Slave]
                this.c = 4;
            } else if (zBooleanValue) {
                this.c = 7;
            } else {
                this.c = 3;
            }
        } else if (AvRoomDataManager.get().isMultiVideoRoom(iIntValue)) {
            this.c = AvRoomDataManager.get().isRoomOwner() ? 5 : 6;
        }
        Context contextRequireContext = requireContext();
        contextRequireContext.getClass();
        ComposeView composeView = new ComposeView(contextRequireContext, (AttributeSet) null, 6);
        composeView.setBackgroundColor(0);
        nh7 viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        composeView.setViewCompositionStrategy(new e3c(viewLifecycleOwner.getLifecycle()));
        composeView.setContent(new androidx.compose.runtime.internal.a(1645717686, true, new dz7(this, 21)));
        return composeView;
    }

    @Override // com.wooya.mobile.base.fragment.BaseBottomSheetDialogFragment
    public final void onStart() {
        super.onStart();
        Dialog dialog = getDialog();
        Window window = dialog != null ? dialog.getWindow() : null;
        if (window != null) {
            window.setLayout(-1, -1);
            window.setGravity(80);
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
        if (getDialog() != null) {
            Dialog dialog2 = getDialog();
            View viewFindViewById = dialog2 != null ? dialog2.findViewById(R.id.design_bottom_sheet) : null;
            FrameLayout frameLayout = viewFindViewById instanceof FrameLayout ? (FrameLayout) viewFindViewById : null;
            if (frameLayout == null) {
                return;
            }
            BottomSheetBehavior.C(frameLayout).L = false;
        }
    }
}