package com.wooya.mobile.room.avroom.dialog.micromode;

import com.wooya.mobile.R;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.databinding.DataBinderMapperImpl;
import com.tongdaxing.xchat_core.ext.WeakReferenceDelegate;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.room.bean.RoomInfo;
import com.wooya.mobile.base.fragment.BaseCustomDialogFragment;
import com.wooya.mobile.room.avroom.dialog.micromode.MicroModelSwitchDialog;
import defpackage.nl3;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;

public final class MicroModelSwitchDialog extends BaseCustomDialogFragment {
    public static final /* synthetic */ kx6[] i = {new MutablePropertyReference1Impl(MicroModelSwitchDialog.class, "_delegate", "get_delegate()Lcom/wooya/mobile/room/avroom/dialog/micromode/MicroModelSwitchDialogDelegate;", 0)};
    public final WeakReferenceDelegate d = new WeakReferenceDelegate();
    public nl3 e;
    public final ta7 f;
    public final ta7 g;
    public boolean h;

    public MicroModelSwitchDialog() {
        final int i2 = 0;
        Function0 function0 = new Function0(this) { // from class: ji8
            public final /* synthetic */ MicroModelSwitchDialog b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int color;
                int i3 = i2;
                MicroModelSwitchDialog microModelSwitchDialog = this.b;
                switch (i3) {
                    case 0:
                        kx6[] kx6VarArr = MicroModelSwitchDialog.i;
                        color = microModelSwitchDialog.requireContext().getColor(R.color.color_666666);
                        break;
                    default:
                        kx6[] kx6VarArr2 = MicroModelSwitchDialog.i;
                        color = microModelSwitchDialog.requireContext().getColor(R.color.color_fffa5a72);
                        break;
                }
                return Integer.valueOf(color);
            }
        };
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.f = a.a(lazyThreadSafetyMode, function0);
        final int i3 = 1;
        this.g = a.a(lazyThreadSafetyMode, new Function0(this) { // from class: ji8
            public final /* synthetic */ MicroModelSwitchDialog b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int color;
                int i4 = i3;
                MicroModelSwitchDialog microModelSwitchDialog = this.b;
                switch (i4) {
                    case 0:
                        kx6[] kx6VarArr = MicroModelSwitchDialog.i;
                        color = microModelSwitchDialog.requireContext().getColor(R.color.color_666666);
                        break;
                    default:
                        kx6[] kx6VarArr2 = MicroModelSwitchDialog.i;
                        color = microModelSwitchDialog.requireContext().getColor(R.color.color_fffa5a72);
                        break;
                }
                return Integer.valueOf(color);
            }
        });
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final void U6() {
        nl3 nl3Var = this.e;
        if (nl3Var == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        nl3Var.b.setOnClickListener(new View.OnClickListener() { // from class: gi8
            public final void onClick(View view) {
                kx6[] kx6VarArr = MicroModelSwitchDialog.i;
                this.a.V6(true);
            }
        });
        nl3 nl3Var2 = this.e;
        if (nl3Var2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        nl3Var2.c.setOnClickListener(new View.OnClickListener() { // from class: hi8
            public final void onClick(View view) {
                kx6[] kx6VarArr = MicroModelSwitchDialog.i;
                this.a.V6(false);
            }
        });
        nl3 nl3Var3 = this.e;
        if (nl3Var3 != null) {
            nl3Var3.e.setOnClickListener(new View.OnClickListener() { // from class: ii8
                public final void onClick(View view) {
                    MicroModelSwitchDialog microModelSwitchDialog = this.a;
                    ki8 ki8Var = (ki8) microModelSwitchDialog.d.getValue(microModelSwitchDialog, MicroModelSwitchDialog.i[0]);
                    if (ki8Var != null) {
                        ki8Var.d5(microModelSwitchDialog.h);
                    }
                    microModelSwitchDialog.dismiss();
                }
            });
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }

    public final void V6(boolean z) {
        this.h = z;
        nl3 nl3Var = this.e;
        if (nl3Var == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        nl3Var.a.setVisibility(z ? 0 : 8);
        nl3 nl3Var2 = this.e;
        if (nl3Var2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        AppCompatTextView appCompatTextView = nl3Var2.f;
        ta7 ta7Var = this.f;
        ta7 ta7Var2 = this.g;
        appCompatTextView.setTextColor(z ? ((Number) ta7Var2.getValue()).intValue() : ((Number) ta7Var.getValue()).intValue());
        nl3 nl3Var3 = this.e;
        if (nl3Var3 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        nl3Var3.d.setVisibility(z ? 8 : 0);
        nl3 nl3Var4 = this.e;
        if (nl3Var4 != null) {
            nl3Var4.g.setTextColor(z ? ((Number) ta7Var.getValue()).intValue() : ((Number) ta7Var2.getValue()).intValue());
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
        } else {
            V6(currentRoomInfo.getSeats() == 9);
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final View onBindView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        int i2 = nl3.h;
        DataBinderMapperImpl dataBinderMapperImpl = r23.a;
        nl3 nl3Var = (nl3) hbe.inflateInternal(layoutInflater, R.layout.dialog_layout_micro_model_switch, viewGroup, false, (Object) null);
        nl3Var.getClass();
        this.e = nl3Var;
        View root = nl3Var.getRoot();
        root.getClass();
        return root;
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final int setContentLayout() {
        return R.layout.dialog_layout_micro_model_switch;
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment, com.wooya.mobile.base.fragment.BaseDialogFragment
    public final int setGravity() {
        return 17;
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final boolean setOnTouchOutSideCancel() {
        return true;
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final void setWindowLayout(Window window) {
        window.setLayout(-2, -2);
    }
}