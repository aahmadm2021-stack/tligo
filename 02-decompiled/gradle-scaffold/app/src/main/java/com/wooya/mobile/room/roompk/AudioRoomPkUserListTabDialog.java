package com.wooya.mobile.room.roompk;

import com.wooya.mobile.R;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBinderMapperImpl;
import androidx.fragment.app.Fragment;
import com.tongdaxing.xchat_core.ext.CoroutineScopeExtKt;
import com.tongdaxing.xchat_core.home.TabInfo;
import com.tongdaxing.xchat_core.manager.room.AppFlowBus;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.room.bean.RoomInfo;
import com.wooya.mobile.base.fragment.BaseMvpDialogFragment;
import com.wooya.mobile.room.roompk.presenter.AudioRoomPkPresenter;
import defpackage.fn3;
import defpackage.iee;
import defpackage.n82;
import defpackage.o46;
import defpackage.o82;
import defpackage.te;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@ev2(AudioRoomPkPresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats), PK Team Leader vs Challenger
 */
public final class AudioRoomPkUserListTabDialog extends BaseMvpDialogFragment<o46, AudioRoomPkPresenter> implements o46, n82 {
    public fn3 i;
    public final ArrayList j;

    public AudioRoomPkUserListTabDialog() {
        RoomInfo roomInfo = AvRoomDataManager.get().getRoomInfo();
        Bundle bundleG = yo2.g(0, "type", "roomId", roomInfo != null ? roomInfo.getRoomId() : 0L);
        AudioRoomPkUserListFragment audioRoomPkUserListFragment = new AudioRoomPkUserListFragment();
        audioRoomPkUserListFragment.setArguments(bundleG);
        RoomInfo roomInfo2 = AvRoomDataManager.get().getRoomInfo();
        Bundle bundleG2 = yo2.g(1, "type", "roomId", roomInfo2 != null ? roomInfo2.getRoomId() : 0L);
        AudioRoomPkUserListFragment audioRoomPkUserListFragment2 = new AudioRoomPkUserListFragment();
        audioRoomPkUserListFragment2.setArguments(bundleG2);
        this.j = y42.d(new AudioRoomPkUserListFragment[]{audioRoomPkUserListFragment, audioRoomPkUserListFragment2});
    }

    @Override // defpackage.n82
    public final void c(int i) {
        fn3 fn3Var = this.i;
        if (fn3Var != null) {
            fn3Var.c.setCurrentItem(i);
        } else {
            Intrinsics.h("binding");
            throw null;
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpDialogFragment
    public final int getRootLayoutId() {
        return 0;
    }

    public final boolean isCancelable() {
        return true;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpDialogFragment
    public final View onBindView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        int i = fn3.d;
        DataBinderMapperImpl dataBinderMapperImpl = r23.a;
        fn3 fn3Var = (fn3) hbe.inflateInternal(layoutInflater, R.layout.dialog_party_room_pk_user_tab, viewGroup, false, (Object) null);
        fn3Var.getClass();
        this.i = fn3Var;
        View root = fn3Var.getRoot();
        root.getClass();
        return root;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpDialogFragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        RoomInfo roomInfo = AvRoomDataManager.get().getRoomInfo();
        long roomId = roomInfo != null ? roomInfo.getRoomId() : 0L;
        AppFlowBus appFlowBus = AppFlowBus.INSTANCE;
        ih7 ih7VarA = androidx.lifecycle.c.a(this);
        appFlowBus.initEvent("BUS_EVENT_ROOM_EVENT");
        CoroutineScopeExtKt.launchIo$default(ih7VarA, (dp2) null, new AudioRoomPkUserListTabDialog$onCreate$$inlined$observeRoomEvent$1(roomId, null, this), 1, (Object) null);
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpDialogFragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        int i = 2;
        ArrayList arrayList = new ArrayList(2);
        arrayList.add(new TabInfo(1, getString(R.string.attention)));
        arrayList.add(new TabInfo(2, getString(R.string.guild)));
        o82 o82Var = new o82((List) arrayList);
        o82Var.l = this;
        o82Var.e = R.color.color_FFFFEE01;
        o82Var.d = R.color.color_white;
        o82Var.f = R.color.color_FFFFEE01;
        o82Var.j = 20;
        r82 r82Var = new r82(requireContext());
        r82Var.setAdapter(o82Var);
        r82Var.setAdjustMode(true);
        fn3 fn3Var = this.i;
        if (fn3Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        fn3Var.b.setNavigator(r82Var);
        fn3 fn3Var2 = this.i;
        if (fn3Var2 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        fn3Var2.c.setAdapter(new te((Fragment) this, i));
        fn3 fn3Var3 = this.i;
        if (fn3Var3 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        fn3Var3.c.setOffscreenPageLimit(2);
        fn3 fn3Var4 = this.i;
        if (fn3Var4 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        iee.b(fn3Var4.b, fn3Var4.c);
        fn3 fn3Var5 = this.i;
        if (fn3Var5 != null) {
            fn3Var5.a.setOnClickListener(new View.OnClickListener() { // from class: rf0
                public final void onClick(View view2) {
                    this.a.dismiss();
                }
            });
        } else {
            Intrinsics.h("binding");
            throw null;
        }
    }
}