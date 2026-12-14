package com.wooya.mobile.room.avroom.dialog.apply;

import com.wooya.mobile.R;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import com.tongdaxing.xchat_core.ext.WeakReferenceDelegate;
import com.tongdaxing.xchat_core.home.TabInfo;
import com.wooya.mobile.base.fragment.BaseCustomDialogFragment;
import com.wooya.mobile.room.avroom.dialog.apply.MultiMicroApplyMasterDialog;
import com.wooya.mobile.room.avroom.fragment.apply.MultiMicroApplyListFragment;
import com.wooya.mobile.room.avroom.fragment.apply.MultiMicroInviteListFragment;
import com.wooya.mobile.ui.widget.magicindicator.MagicIndicator;
import com.wooya.mobile.ui.widget.viewpager.RtlViewPagerFixed;
import defpackage.iee;
import defpackage.j47;
import defpackage.ls8;
import defpackage.n82;
import defpackage.o82;
import java.util.ArrayList;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats), Host / Room Owner vs Audience
 * Domain Role Signals: MultiMicroApplyMasterDialog, MultiMicroApplyListFragment, MultiMicroApplyMasterDialogDelegate, multiMicroApplyMasterDialog, multiMicroApplyListFragment
 */

public final class MultiMicroApplyMasterDialog extends BaseCustomDialogFragment implements n82 {
    public int d;
    public int e = -2;
    public final WeakReferenceDelegate f = new WeakReferenceDelegate();
    public j47 g;
    public final ta7 h;
    public final ta7 i;
    public static final /* synthetic */ kx6[] k = {new MutablePropertyReference1Impl(MultiMicroApplyMasterDialog.class, "_delegate", "get_delegate()Lcom/wooya/mobile/room/avroom/dialog/apply/MultiMicroApplyMasterDialogDelegate;", 0)};
    public static final jkf j = new jkf(26);

    public MultiMicroApplyMasterDialog() {
        final int i = 0;
        Function0 function0 = new Function0(this) { // from class: ks8
            public final /* synthetic */ MultiMicroApplyMasterDialog b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i2 = i;
                MultiMicroApplyMasterDialog multiMicroApplyMasterDialog = this.b;
                switch (i2) {
                    case 0:
                        jkf jkfVar = MultiMicroApplyMasterDialog.j;
                        ArrayList arrayList = new ArrayList(2);
                        arrayList.add(new TabInfo(1, multiMicroApplyMasterDialog.getString(R.string.queue)));
                        arrayList.add(new TabInfo(2, multiMicroApplyMasterDialog.getString(R.string.invite_text)));
                        return arrayList;
                    default:
                        jkf jkfVar2 = MultiMicroApplyMasterDialog.j;
                        ArrayList arrayList2 = new ArrayList(2);
                        Bundle arguments = multiMicroApplyMasterDialog.getArguments();
                        long j2 = arguments != null ? arguments.getLong("roomId") : 0L;
                        MultiMicroApplyListFragment multiMicroApplyListFragment = new MultiMicroApplyListFragment();
                        Bundle bundle = new Bundle();
                        bundle.putLong("roomId", j2);
                        multiMicroApplyListFragment.setArguments(bundle);
                        arrayList2.add(multiMicroApplyListFragment);
                        int i3 = multiMicroApplyMasterDialog.e;
                        MultiMicroInviteListFragment multiMicroInviteListFragment = new MultiMicroInviteListFragment();
                        Bundle bundle2 = new Bundle();
                        bundle2.putInt("INVITE_MICRO_POSITION", i3);
                        multiMicroInviteListFragment.setArguments(bundle2);
                        arrayList2.add(multiMicroInviteListFragment);
                        return arrayList2;
                }
            }
        };
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.h = a.a(lazyThreadSafetyMode, function0);
        final int i2 = 1;
        this.i = a.a(lazyThreadSafetyMode, new Function0(this) { // from class: ks8
            public final /* synthetic */ MultiMicroApplyMasterDialog b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i3 = i2;
                MultiMicroApplyMasterDialog multiMicroApplyMasterDialog = this.b;
                switch (i3) {
                    case 0:
                        jkf jkfVar = MultiMicroApplyMasterDialog.j;
                        ArrayList arrayList = new ArrayList(2);
                        arrayList.add(new TabInfo(1, multiMicroApplyMasterDialog.getString(R.string.queue)));
                        arrayList.add(new TabInfo(2, multiMicroApplyMasterDialog.getString(R.string.invite_text)));
                        return arrayList;
                    default:
                        jkf jkfVar2 = MultiMicroApplyMasterDialog.j;
                        ArrayList arrayList2 = new ArrayList(2);
                        Bundle arguments = multiMicroApplyMasterDialog.getArguments();
                        long j2 = arguments != null ? arguments.getLong("roomId") : 0L;
                        MultiMicroApplyListFragment multiMicroApplyListFragment = new MultiMicroApplyListFragment();
                        Bundle bundle = new Bundle();
                        bundle.putLong("roomId", j2);
                        multiMicroApplyListFragment.setArguments(bundle);
                        arrayList2.add(multiMicroApplyListFragment);
                        int i4 = multiMicroApplyMasterDialog.e;
                        MultiMicroInviteListFragment multiMicroInviteListFragment = new MultiMicroInviteListFragment();
                        Bundle bundle2 = new Bundle();
                        bundle2.putInt("INVITE_MICRO_POSITION", i4);
                        multiMicroInviteListFragment.setArguments(bundle2);
                        arrayList2.add(multiMicroInviteListFragment);
                        return arrayList2;
                }
            }
        });
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final void U6() {
        j47 j47Var = this.g;
        if (j47Var != null) {
            j47Var.b.setOnClickListener(new ls8(this, 0));
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }

    @Override // defpackage.n82
    public final void c(int i) {
        j47 j47Var = this.g;
        if (j47Var != null) {
            j47Var.d.x(i, true);
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final void initArguments(Bundle bundle) {
        this.d = bundle != null ? bundle.getInt("ITEM_POSITION", 0) : 0;
        this.e = bundle != null ? bundle.getInt("INVITE_MICRO_POSITION", -2) : -2;
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final void initiate() {
        j47 j47Var = this.g;
        if (j47Var == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        MagicIndicator magicIndicator = j47Var.c;
        r82 r82Var = new r82(getContext());
        ta7 ta7Var = this.h;
        o82 o82Var = new o82((List) ta7Var.getValue());
        o82Var.l = this;
        o82Var.d = R.color.white_alpha_50;
        o82Var.f = R.color.white;
        o82Var.e = R.color.white;
        o82Var.c = 20.0f;
        o82Var.g = 13.0f;
        r82Var.setAdapter(o82Var);
        magicIndicator.setNavigator(r82Var);
        j47 j47Var2 = this.g;
        if (j47Var2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        RtlViewPagerFixed rtlViewPagerFixed = j47Var2.d;
        rtlViewPagerFixed.setAdapter(new nv0(getChildFragmentManager(), (List) this.i.getValue()));
        rtlViewPagerFixed.x(this.d, true);
        rtlViewPagerFixed.setOffscreenPageLimit(((List) ta7Var.getValue()).size());
        j47 j47Var3 = this.g;
        if (j47Var3 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        r82 navigator = j47Var3.c.getNavigator();
        if (navigator != null) {
            navigator.c(this.d);
        }
        j47 j47Var4 = this.g;
        if (j47Var4 != null) {
            iee.a(j47Var4.c, j47Var4.d);
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final View onBindView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        j47 j47VarBind = j47.bind(layoutInflater.inflate(R.layout.layout_dialog_multi_micro_apply, viewGroup, false));
        j47VarBind.getClass();
        this.g = j47VarBind;
        FrameLayout frameLayout = j47VarBind.a;
        frameLayout.getClass();
        return frameLayout;
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final int setContentLayout() {
        return R.layout.layout_dialog_multi_micro_apply;
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment, com.wooya.mobile.base.fragment.BaseDialogFragment
    public final int setGravity() {
        return 80;
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final void setWindowLayout(Window window) {
        window.setLayout(-1, -2);
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final void S6(View view) {
    }
}