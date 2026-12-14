package com.wooya.mobile.room.dialog.pk;

import com.wooya.mobile.R;

import android.os.Bundle;
import android.view.View;
import android.view.Window;
import androidx.appcompat.widget.AppCompatImageView;
import com.tongdaxing.xchat_core.ext.WeakReferenceDelegate;
import com.tongdaxing.xchat_core.home.HomeRoom;
import com.tongdaxing.xchat_core.home.TabInfo;
import com.wooya.mobile.base.fragment.BaseCustomDialogFragment;
import com.wooya.mobile.room.avroom.fragment.pk.PkPreparedStartFriendItemFragment;
import com.wooya.mobile.room.dialog.pk.PkPreparedStartFriendDialog;
import com.wooya.mobile.ui.widget.magicindicator.MagicIndicator;
import defpackage.hd9;
import defpackage.iee;
import defpackage.ls8;
import defpackage.n82;
import defpackage.o82;
import java.util.ArrayList;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: PK Leader vs Competitor
 * Detected Roles: PK Team Leader vs Challenger
 * Domain Role Signals: PkPreparedStartFriendItemFragment, PkPreparedStartFriendDialog, pkPreparedStartFriendDialog, pkPreparedStartFriendItemFragment, pkPreparedStartFriendItemFragment2
 */

public final class PkPreparedStartFriendDialog extends BaseCustomDialogFragment implements n82, hd9 {
    public AppCompatImageView d;
    public MagicIndicator e;
    public f5b f;
    public final WeakReferenceDelegate g = new WeakReferenceDelegate();
    public final ta7 h;
    public final ta7 i;
    public static final /* synthetic */ kx6[] k = {new MutablePropertyReference1Impl(PkPreparedStartFriendDialog.class, "_delegate", "get_delegate()Lcom/wooya/mobile/room/avroom/widget/pk/OnPreparedPkStartDelegate;", 0)};
    public static final jkf j = new jkf(29);

    public PkPreparedStartFriendDialog() {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        final int i = 0;
        this.h = a.a(lazyThreadSafetyMode, new Function0(this) { // from class: lu9
            public final /* synthetic */ PkPreparedStartFriendDialog b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i2 = i;
                PkPreparedStartFriendDialog pkPreparedStartFriendDialog = this.b;
                switch (i2) {
                    case 0:
                        jkf jkfVar = PkPreparedStartFriendDialog.j;
                        ArrayList arrayList = new ArrayList(2);
                        arrayList.add(new TabInfo(1, pkPreparedStartFriendDialog.getString(R.string.pk_friends)));
                        arrayList.add(new TabInfo(2, pkPreparedStartFriendDialog.getString(R.string.pk_agency)));
                        return arrayList;
                    default:
                        jkf jkfVar2 = PkPreparedStartFriendDialog.j;
                        ArrayList arrayList2 = new ArrayList(2);
                        PkPreparedStartFriendItemFragment.h.getClass();
                        PkPreparedStartFriendItemFragment pkPreparedStartFriendItemFragment = new PkPreparedStartFriendItemFragment();
                        Bundle bundle = new Bundle();
                        bundle.putBoolean("FRIEND_TYPE", true);
                        pkPreparedStartFriendItemFragment.setArguments(bundle);
                        kx6[] kx6VarArr = PkPreparedStartFriendItemFragment.i;
                        pkPreparedStartFriendItemFragment.g.setValue(pkPreparedStartFriendItemFragment, kx6VarArr[0], pkPreparedStartFriendDialog);
                        arrayList2.add(pkPreparedStartFriendItemFragment);
                        PkPreparedStartFriendItemFragment pkPreparedStartFriendItemFragment2 = new PkPreparedStartFriendItemFragment();
                        Bundle bundle2 = new Bundle();
                        bundle2.putBoolean("FRIEND_TYPE", false);
                        pkPreparedStartFriendItemFragment2.setArguments(bundle2);
                        pkPreparedStartFriendItemFragment2.g.setValue(pkPreparedStartFriendItemFragment2, kx6VarArr[0], pkPreparedStartFriendDialog);
                        arrayList2.add(pkPreparedStartFriendItemFragment2);
                        return arrayList2;
                }
            }
        });
        final int i2 = 1;
        this.i = a.a(lazyThreadSafetyMode, new Function0(this) { // from class: lu9
            public final /* synthetic */ PkPreparedStartFriendDialog b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i3 = i2;
                PkPreparedStartFriendDialog pkPreparedStartFriendDialog = this.b;
                switch (i3) {
                    case 0:
                        jkf jkfVar = PkPreparedStartFriendDialog.j;
                        ArrayList arrayList = new ArrayList(2);
                        arrayList.add(new TabInfo(1, pkPreparedStartFriendDialog.getString(R.string.pk_friends)));
                        arrayList.add(new TabInfo(2, pkPreparedStartFriendDialog.getString(R.string.pk_agency)));
                        return arrayList;
                    default:
                        jkf jkfVar2 = PkPreparedStartFriendDialog.j;
                        ArrayList arrayList2 = new ArrayList(2);
                        PkPreparedStartFriendItemFragment.h.getClass();
                        PkPreparedStartFriendItemFragment pkPreparedStartFriendItemFragment = new PkPreparedStartFriendItemFragment();
                        Bundle bundle = new Bundle();
                        bundle.putBoolean("FRIEND_TYPE", true);
                        pkPreparedStartFriendItemFragment.setArguments(bundle);
                        kx6[] kx6VarArr = PkPreparedStartFriendItemFragment.i;
                        pkPreparedStartFriendItemFragment.g.setValue(pkPreparedStartFriendItemFragment, kx6VarArr[0], pkPreparedStartFriendDialog);
                        arrayList2.add(pkPreparedStartFriendItemFragment);
                        PkPreparedStartFriendItemFragment pkPreparedStartFriendItemFragment2 = new PkPreparedStartFriendItemFragment();
                        Bundle bundle2 = new Bundle();
                        bundle2.putBoolean("FRIEND_TYPE", false);
                        pkPreparedStartFriendItemFragment2.setArguments(bundle2);
                        pkPreparedStartFriendItemFragment2.g.setValue(pkPreparedStartFriendItemFragment2, kx6VarArr[0], pkPreparedStartFriendDialog);
                        arrayList2.add(pkPreparedStartFriendItemFragment2);
                        return arrayList2;
                }
            }
        });
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final void S6(View view) {
        this.d = view.findViewById(R.id.iv_back);
        this.e = view.findViewById(R.id.magic_indicator);
        this.f = view.findViewById(R.id.viewpager);
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final void U6() {
        AppCompatImageView appCompatImageView = this.d;
        if (appCompatImageView != null) {
            appCompatImageView.setOnClickListener(new ls8(this, 5));
        }
    }

    @Override // defpackage.n82
    public final void c(int i) {
        f5b f5bVar = this.f;
        if (f5bVar != null) {
            f5bVar.x(i, true);
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final void initiate() {
        MagicIndicator magicIndicator = this.e;
        ta7 ta7Var = this.h;
        if (magicIndicator != null) {
            r82 r82Var = new r82(getContext());
            o82 o82Var = new o82((List) ta7Var.getValue());
            o82Var.l = this;
            o82Var.d = R.color.white_alpha_50;
            o82Var.f = R.color.white;
            o82Var.e = R.color.white;
            o82Var.c = 20.0f;
            o82Var.g = 13.0f;
            r82Var.setAdapter(o82Var);
            magicIndicator.setNavigator(r82Var);
        }
        f5b f5bVar = this.f;
        if (f5bVar != null) {
            f5bVar.setAdapter(new nv0(getChildFragmentManager(), (ArrayList) this.i.getValue()));
            f5bVar.setOffscreenPageLimit(((List) ta7Var.getValue()).size());
        }
        iee.a(this.e, this.f);
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final int setContentLayout() {
        return R.layout.dialog_layout_pk_prepared_start_friend;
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
        window.getAttributes().dimAmount = 0.0f;
        window.setLayout(-1, -2);
    }

    @Override // defpackage.hd9
    public final void v6(HomeRoom homeRoom) {
        hd9 hd9Var = (hd9) this.g.getValue(this, k[0]);
        if (hd9Var != null) {
            hd9Var.v6(homeRoom);
        }
        dismiss();
    }
}