package com.wooya.mobile.room.dialog;

import com.wooya.mobile.R;

import android.graphics.Typeface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import com.tongdaxing.xchat_core.BaseMvpPresenter;
import com.wooya.mobile.base.fragment.BaseMvpDialogFragment;
import com.wooya.mobile.ui.widget.magicindicator.MagicIndicator;
import defpackage.bo3;
import defpackage.iee;
import defpackage.n82;
import defpackage.o82;
import defpackage.te;
import java.util.ArrayList;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@ev2(BaseMvpPresenter.class)
public final class ShareRoomTabDialog extends BaseMvpDialogFragment<h66, BaseMvpPresenter<h66>> implements n82 {
    public bo3 i;
    public final ta7 j = kotlin.a.a(LazyThreadSafetyMode.NONE, new h3b(this, 12));
    public final ArrayList k = new ArrayList();

    @Override // defpackage.n82
    public final void c(int i) {
        bo3 bo3Var = this.i;
        if (bo3Var != null) {
            bo3Var.d.setCurrentItem(i);
        } else {
            Intrinsics.h("binding");
            throw null;
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpDialogFragment
    public final int getRootLayoutId() {
        return 0;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpDialogFragment
    public final View onBindView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        bo3 bo3VarBind = bo3.bind(layoutInflater.inflate(R.layout.dialog_share_room_tab, viewGroup, false));
        bo3VarBind.getClass();
        this.i = bo3VarBind;
        FrameLayout frameLayout = bo3VarBind.a;
        frameLayout.getClass();
        return frameLayout;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpDialogFragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        ShareRoomThridFragment shareRoomThridFragment = new ShareRoomThridFragment();
        ArrayList arrayList = this.k;
        arrayList.add(shareRoomThridFragment);
        ShareRoomUserFragment shareRoomUserFragment = new ShareRoomUserFragment();
        Bundle bundle2 = new Bundle();
        bundle2.putInt("type", 0);
        shareRoomUserFragment.setArguments(bundle2);
        arrayList.add(shareRoomUserFragment);
        ShareRoomUserFragment shareRoomUserFragment2 = new ShareRoomUserFragment();
        Bundle bundle3 = new Bundle();
        bundle3.putInt("type", 1);
        shareRoomUserFragment2.setArguments(bundle3);
        arrayList.add(shareRoomUserFragment2);
        ShareRoomUserFragment shareRoomUserFragment3 = new ShareRoomUserFragment();
        Bundle bundle4 = new Bundle();
        bundle4.putInt("type", 2);
        shareRoomUserFragment3.setArguments(bundle4);
        arrayList.add(shareRoomUserFragment3);
        bo3 bo3Var = this.i;
        if (bo3Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        MagicIndicator magicIndicator = bo3Var.c;
        r82 r82Var = new r82(requireContext());
        o82 o82Var = new o82((List) this.j.getValue());
        o82Var.l = this;
        o82Var.d = R.color.color_999999;
        o82Var.f = R.color.color_333333;
        o82Var.e = R.color.color_333333;
        o82Var.k = Typeface.DEFAULT_BOLD;
        r82Var.setAdjustMode(false);
        o82Var.c = 12.0f;
        o82Var.g = 10.0f;
        o82Var.h = 4.0f;
        o82Var.j = 16;
        r82Var.setAdapter(o82Var);
        magicIndicator.setNavigator(r82Var);
        bo3 bo3Var2 = this.i;
        if (bo3Var2 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        bo3Var2.d.setAdapter(new te((Fragment) this, 28));
        bo3 bo3Var3 = this.i;
        if (bo3Var3 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        bo3Var3.d.setOffscreenPageLimit(arrayList.size());
        bo3 bo3Var4 = this.i;
        if (bo3Var4 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        bo3Var4.b.setOnClickListener(new View.OnClickListener() { // from class: yrb
            public final void onClick(View view2) {
                this.a.dismiss();
            }
        });
        bo3 bo3Var5 = this.i;
        if (bo3Var5 != null) {
            iee.b(bo3Var5.c, bo3Var5.d);
        } else {
            Intrinsics.h("binding");
            throw null;
        }
    }
}