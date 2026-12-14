package com.wooya.mobile.room.dialog.packet;

import com.wooya.mobile.R;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBinderMapperImpl;
import androidx.fragment.app.a0;
import com.tongdaxing.xchat_core.AppViewModel;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.tongdaxing.xchat_core.ext.WeakReferenceDelegate;
import com.tongdaxing.xchat_core.home.TabInfo;
import com.tongdaxing.xchat_core.initial.ClientConfigure;
import com.wooya.mobile.base.fragment.BaseCustomDialogFragment;
import com.wooya.mobile.room.avroom.fragment.redpackage.RoomLuckyBagFragment;
import com.wooya.mobile.room.avroom.fragment.redpackage.WorldLuckyBagFragment;
import com.wooya.mobile.room.dialog.packet.RoomLuckyBagDialog;
import defpackage.iee;
import defpackage.kea;
import defpackage.lv0;
import defpackage.qt9;
import defpackage.rl3;
import defpackage.rza;
import defpackage.tq2;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;

public final class RoomLuckyBagDialog extends BaseCustomDialogFragment implements rza, kea, qt9 {
    public rl3 d;
    public final WeakReferenceDelegate e = new WeakReferenceDelegate();
    public final long f = System.currentTimeMillis();
    public static final /* synthetic */ kx6[] h = {new MutablePropertyReference1Impl(RoomLuckyBagDialog.class, "_delegate", "get_delegate()Lcom/wooya/mobile/room/dialog/packet/RoomLuckyBagDialogDelegate;", 0)};
    public static final dw9 g = new dw9(3);

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final void U6() {
        rl3 rl3Var = this.d;
        if (rl3Var == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        rl3Var.e.setOnClickListener(new View.OnClickListener() { // from class: oza
            public final void onClick(View view) {
                dw9 dw9Var = RoomLuckyBagDialog.g;
                this.a.dismiss();
            }
        });
        rl3 rl3Var2 = this.d;
        if (rl3Var2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        rl3Var2.a.setOnClickListener(new View.OnClickListener() { // from class: pza
            public final void onClick(View view) {
                dw9 dw9Var = RoomLuckyBagDialog.g;
                this.a.V6(true);
            }
        });
        rl3 rl3Var3 = this.d;
        if (rl3Var3 != null) {
            rl3Var3.f.setOnClickListener(new View.OnClickListener() { // from class: qza
                public final void onClick(View view) {
                    dw9 dw9Var = RoomLuckyBagDialog.g;
                    this.a.V6(false);
                }
            });
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }

    public final void V6(boolean z) {
        rl3 rl3Var = this.d;
        if (rl3Var == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        CommonViewExtKt.visible(rl3Var.b, !z);
        rl3 rl3Var2 = this.d;
        if (rl3Var2 != null) {
            CommonViewExtKt.visible(rl3Var2.c, z);
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }

    @Override // defpackage.kea
    public final void c(int i) {
        rl3 rl3Var = this.d;
        if (rl3Var != null) {
            rl3Var.i.setCurrentItem(i);
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }

    @Override // defpackage.qt9
    public final void h1(int i) {
        rl3 rl3Var = this.d;
        if (rl3Var != null) {
            rl3Var.i.setCurrentItem(i);
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final void initiate() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new TabInfo(1, getString(R.string.room_lucky_bags)));
        arrayList.add(new TabInfo(2, getString(R.string.world_lucky_bags)));
        tq2 tq2Var = new tq2(this, arrayList);
        r82 r82Var = new r82(this.c);
        r82Var.setAdapter(tq2Var);
        r82Var.setAdjustMode(true);
        rl3 rl3Var = this.d;
        if (rl3Var == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        rl3Var.d.setNavigator(r82Var);
        a0 childFragmentManager = getChildFragmentManager();
        childFragmentManager.getClass();
        ArrayList arrayList2 = new ArrayList(2);
        RoomLuckyBagFragment.f.getClass();
        RoomLuckyBagFragment roomLuckyBagFragment = new RoomLuckyBagFragment();
        roomLuckyBagFragment.e.setValue(roomLuckyBagFragment, RoomLuckyBagFragment.g[0], this);
        arrayList2.add(roomLuckyBagFragment);
        WorldLuckyBagFragment.i.getClass();
        WorldLuckyBagFragment worldLuckyBagFragment = new WorldLuckyBagFragment();
        worldLuckyBagFragment.h.setValue(worldLuckyBagFragment, WorldLuckyBagFragment.j[0], this);
        arrayList2.add(worldLuckyBagFragment);
        lv0 lv0Var = new lv0(childFragmentManager, 0);
        lv0Var.g = arrayList2;
        rl3 rl3Var2 = this.d;
        if (rl3Var2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        rl3Var2.i.setAdapter(lv0Var);
        rl3 rl3Var3 = this.d;
        if (rl3Var3 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        iee.a(rl3Var3.d, rl3Var3.i);
        rl3 rl3Var4 = this.d;
        if (rl3Var4 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        rl3Var4.i.setOffscreenPageLimit(2);
        ClientConfigure clientConfigure = DemoCache.readClientConfigure();
        int i = 5;
        if (clientConfigure != null) {
            double luckyBagFeeRatio = clientConfigure.getLuckyBagFeeRatio();
            if (luckyBagFeeRatio > 0.0d) {
                i = (int) (luckyBagFeeRatio * 100.0d);
            }
        }
        rl3 rl3Var5 = this.d;
        if (rl3Var5 != null) {
            rl3Var5.h.setText(getString(R.string.rule_content, new Object[]{z8.j(i, "%")}));
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }

    @Override // defpackage.rza
    public final void j6(String str) {
        if (str == null || str.length() == 0) {
            dismiss();
            return;
        }
        rza rzaVar = (rza) this.e.getValue(this, h[0]);
        if (rzaVar != null) {
            rzaVar.j6(str);
        }
        dismiss();
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final View onBindView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        int i = rl3.j;
        DataBinderMapperImpl dataBinderMapperImpl = r23.a;
        rl3 rl3Var = (rl3) hbe.inflateInternal(layoutInflater, R.layout.dialog_layout_room_lucky_bag, viewGroup, false, (Object) null);
        rl3Var.getClass();
        this.d = rl3Var;
        ConstraintLayout constraintLayout = rl3Var.g;
        constraintLayout.getClass();
        return constraintLayout;
    }

    public final void onDestroyView() {
        long j = this.f;
        if (j > 0) {
            AppViewModel.Companion.get().updateRoomGamePlayTime("9", System.currentTimeMillis() - j);
        }
        super/*androidx.fragment.app.DialogFragment*/.onDestroyView();
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final int setContentLayout() {
        return R.layout.dialog_layout_room_lucky_bag;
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
        WindowManager.LayoutParams attributes = window.getAttributes();
        if (attributes != null) {
            attributes.dimAmount = 0.0f;
        }
        window.setLayout(-1, -1);
    }

    @Override // defpackage.rza
    public final void t5(String str, String str2) {
        if (str == null || str.length() == 0 || str2 == null || str2.length() == 0) {
            dismiss();
            return;
        }
        rza rzaVar = (rza) this.e.getValue(this, h[0]);
        if (rzaVar != null) {
            rzaVar.t5(str, str2);
        }
        dismiss();
    }
}