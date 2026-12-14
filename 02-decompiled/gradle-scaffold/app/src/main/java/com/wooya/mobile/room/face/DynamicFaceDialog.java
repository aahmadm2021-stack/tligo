package com.wooya.mobile.room.face;

import com.wooya.mobile.R;

import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.netease.nim.uikit.session.emoji.IEmoticonSelectedListener;
import com.tongdaxing.xchat_core.room.face.DynamicFaceDialogDelegate;
import com.tongdaxing.xchat_core.room.face.IFaceCore;
import com.tongdaxing.xchat_core.room.face.NewFaceInfo;
import com.wooya.mobile.base.fragment.BaseBottomSheetDialogFragment;
import com.wooya.mobile.room.face.DynamicFaceDialog;
import defpackage.kk3;
import kotlin.Metadata;
import kotlin.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

public final class DynamicFaceDialog extends BaseBottomSheetDialogFragment implements DynamicFaceDialogDelegate, IEmoticonSelectedListener {
    public kk3 c;
    public final ta7 d;
    public final ta7 e;

    public DynamicFaceDialog() {
        final int i = 0;
        this.d = a.b(new Function0(this) { // from class: l54
            public final /* synthetic */ DynamicFaceDialog b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i2 = i;
                DynamicFaceDialog dynamicFaceDialog = this.b;
                switch (i2) {
                    case 0:
                        Bundle arguments = dynamicFaceDialog.getArguments();
                        return Integer.valueOf(arguments != null ? arguments.getInt("roomLevel") : 0);
                    default:
                        Bundle arguments2 = dynamicFaceDialog.getArguments();
                        return Boolean.valueOf(arguments2 != null ? arguments2.getBoolean("showRoomLevelFace") : false);
                }
            }
        });
        final int i2 = 1;
        this.e = a.b(new Function0(this) { // from class: l54
            public final /* synthetic */ DynamicFaceDialog b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i3 = i2;
                DynamicFaceDialog dynamicFaceDialog = this.b;
                switch (i3) {
                    case 0:
                        Bundle arguments = dynamicFaceDialog.getArguments();
                        return Integer.valueOf(arguments != null ? arguments.getInt("roomLevel") : 0);
                    default:
                        Bundle arguments2 = dynamicFaceDialog.getArguments();
                        return Boolean.valueOf(arguments2 != null ? arguments2.getBoolean("showRoomLevelFace") : false);
                }
            }
        });
    }

    @Override // com.wooya.mobile.base.fragment.BaseBottomSheetDialogFragment
    public final int bottomBarBgColor() {
        return -15264992;
    }

    public final void dismiss() {
        try {
            super.dismiss();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void dynamicFaceDialogDelegateOnUnzipSuccess() {
        wt6.K("DynamicFaceDialog", "dynamicFaceDialogDelegateOnUnzipSuccess", new long[]{701, 1005});
        if (isAdded()) {
            kk3 kk3Var = this.c;
            if (kk3Var != null) {
                kk3Var.b.show(this);
            } else {
                Intrinsics.h("_binding");
                throw null;
            }
        }
    }

    public final int getTheme() {
        return R.style.TransparentBottomSheetDialogTheme;
    }

    public final void onCreate(Bundle bundle) {
        super/*androidx.fragment.app.DialogFragment*/.onCreate(bundle);
        setCancelable(true);
        fo2.b(this);
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        kk3 kk3VarInflate = kk3.inflate(getLayoutInflater());
        kk3VarInflate.getClass();
        this.c = kk3VarInflate;
        return kk3VarInflate.a;
    }

    @Override // com.wooya.mobile.base.fragment.BaseBottomSheetDialogFragment
    public final void onDestroyView() {
        fo2.e(this);
        super.onDestroyView();
    }

    public final void onFaceSelected(String str, NewFaceInfo newFaceInfo) {
        Integer numValueOf = fo2.c(IFaceCore.class).isShowingFace() ? null : newFaceInfo != null ? Integer.valueOf(newFaceInfo.getId()) : null;
        if (numValueOf != null) {
            fo2.c(IFaceCore.class).sendFace(numValueOf.intValue());
            dismiss();
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseBottomSheetDialogFragment
    public final void onStart() {
        Window window;
        Window window2;
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog != null && (window2 = dialog.getWindow()) != null) {
            window2.setBackgroundDrawable(new ColorDrawable(0));
        }
        Dialog dialog2 = getDialog();
        if (dialog2 == null || (window = dialog2.getWindow()) == null) {
            return;
        }
        window.setLayout(-1, -2);
    }

    @Override // com.wooya.mobile.base.fragment.BaseBottomSheetDialogFragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        fo2.c(IFaceCore.class).bindDelegate(this);
        kk3 kk3Var = this.c;
        if (kk3Var == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        kk3Var.b.setRoomLevel(((Number) this.d.getValue()).intValue());
        kk3 kk3Var2 = this.c;
        if (kk3Var2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        kk3Var2.b.setShowRoom(((Boolean) this.e.getValue()).booleanValue());
        kk3 kk3Var3 = this.c;
        if (kk3Var3 != null) {
            kk3Var3.b.show(this);
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }

    public final void onEmojiSelected(String str) {
    }

    public final void onStickerSelected(String str, String str2) {
    }
}