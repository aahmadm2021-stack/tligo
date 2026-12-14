package com.wooya.mobile.room.roompk;

import com.wooya.mobile.R;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBinderMapperImpl;
import androidx.fragment.app.Fragment;
import com.tongdaxing.xchat_core.ext.CoroutineScopeExtKt;
import com.tongdaxing.xchat_core.manager.room.AppFlowBus;
import com.wooya.mobile.base.fragment.BaseMvpDialogFragment;
import com.wooya.mobile.room.roompk.AudioRoomPkSenderListFragment;
import com.wooya.mobile.room.roompk.AudioRoomPkSenderListTabDialog;
import com.wooya.mobile.room.roompk.presenter.AudioRoomPkPresenter;
import defpackage.bn3;
import defpackage.n82;
import defpackage.nf0;
import defpackage.o46;
import defpackage.te;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@ev2(AudioRoomPkPresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats)
 */
public final class AudioRoomPkSenderListTabDialog extends BaseMvpDialogFragment<o46, AudioRoomPkPresenter> implements o46, n82 {
    public bn3 i;
    public final ta7 j;
    public final ta7 k;
    public final ta7 l;
    public final ta7 m;
    public final ta7 n;

    public AudioRoomPkSenderListTabDialog() {
        final int i = 0;
        this.j = kotlin.a.b(new Function0(this) { // from class: mf0
            public final /* synthetic */ AudioRoomPkSenderListTabDialog b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i2 = i;
                AudioRoomPkSenderListTabDialog audioRoomPkSenderListTabDialog = this.b;
                switch (i2) {
                    case 0:
                        Bundle arguments = audioRoomPkSenderListTabDialog.getArguments();
                        return Boolean.valueOf(arguments != null ? arguments.getBoolean("isInPkLeft") : true);
                    case 1:
                        Bundle arguments2 = audioRoomPkSenderListTabDialog.getArguments();
                        return Boolean.valueOf(arguments2 != null ? arguments2.getBoolean("isLeft") : true);
                    case 2:
                        Bundle arguments3 = audioRoomPkSenderListTabDialog.getArguments();
                        return Long.valueOf(arguments3 != null ? arguments3.getLong("roomId") : 0L);
                    case 3:
                        Bundle arguments4 = audioRoomPkSenderListTabDialog.getArguments();
                        return Long.valueOf(arguments4 != null ? arguments4.getLong("otherRoomId") : 0L);
                    default:
                        ta7 ta7Var = audioRoomPkSenderListTabDialog.m;
                        ta7 ta7Var2 = audioRoomPkSenderListTabDialog.j;
                        long jU6 = ((Boolean) ta7Var2.getValue()).booleanValue() ? audioRoomPkSenderListTabDialog.U6() : ((Number) ta7Var.getValue()).longValue();
                        long jU7 = !((Boolean) ta7Var2.getValue()).booleanValue() ? audioRoomPkSenderListTabDialog.U6() : ((Number) ta7Var.getValue()).longValue();
                        Bundle bundleD = pze.d(jU6, "roomId");
                        bundleD.putLong("otherRoomId", jU7);
                        AudioRoomPkSenderListFragment audioRoomPkSenderListFragment = new AudioRoomPkSenderListFragment();
                        audioRoomPkSenderListFragment.setArguments(bundleD);
                        long jU8 = !((Boolean) ta7Var2.getValue()).booleanValue() ? audioRoomPkSenderListTabDialog.U6() : ((Number) ta7Var.getValue()).longValue();
                        long jU9 = ((Boolean) ta7Var2.getValue()).booleanValue() ? audioRoomPkSenderListTabDialog.U6() : ((Number) ta7Var.getValue()).longValue();
                        Bundle bundleD2 = pze.d(jU8, "roomId");
                        bundleD2.putLong("otherRoomId", jU9);
                        AudioRoomPkSenderListFragment audioRoomPkSenderListFragment2 = new AudioRoomPkSenderListFragment();
                        audioRoomPkSenderListFragment2.setArguments(bundleD2);
                        return y42.d(new AudioRoomPkSenderListFragment[]{audioRoomPkSenderListFragment, audioRoomPkSenderListFragment2});
                }
            }
        });
        final int i2 = 1;
        this.k = kotlin.a.b(new Function0(this) { // from class: mf0
            public final /* synthetic */ AudioRoomPkSenderListTabDialog b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i3 = i2;
                AudioRoomPkSenderListTabDialog audioRoomPkSenderListTabDialog = this.b;
                switch (i3) {
                    case 0:
                        Bundle arguments = audioRoomPkSenderListTabDialog.getArguments();
                        return Boolean.valueOf(arguments != null ? arguments.getBoolean("isInPkLeft") : true);
                    case 1:
                        Bundle arguments2 = audioRoomPkSenderListTabDialog.getArguments();
                        return Boolean.valueOf(arguments2 != null ? arguments2.getBoolean("isLeft") : true);
                    case 2:
                        Bundle arguments3 = audioRoomPkSenderListTabDialog.getArguments();
                        return Long.valueOf(arguments3 != null ? arguments3.getLong("roomId") : 0L);
                    case 3:
                        Bundle arguments4 = audioRoomPkSenderListTabDialog.getArguments();
                        return Long.valueOf(arguments4 != null ? arguments4.getLong("otherRoomId") : 0L);
                    default:
                        ta7 ta7Var = audioRoomPkSenderListTabDialog.m;
                        ta7 ta7Var2 = audioRoomPkSenderListTabDialog.j;
                        long jU6 = ((Boolean) ta7Var2.getValue()).booleanValue() ? audioRoomPkSenderListTabDialog.U6() : ((Number) ta7Var.getValue()).longValue();
                        long jU7 = !((Boolean) ta7Var2.getValue()).booleanValue() ? audioRoomPkSenderListTabDialog.U6() : ((Number) ta7Var.getValue()).longValue();
                        Bundle bundleD = pze.d(jU6, "roomId");
                        bundleD.putLong("otherRoomId", jU7);
                        AudioRoomPkSenderListFragment audioRoomPkSenderListFragment = new AudioRoomPkSenderListFragment();
                        audioRoomPkSenderListFragment.setArguments(bundleD);
                        long jU8 = !((Boolean) ta7Var2.getValue()).booleanValue() ? audioRoomPkSenderListTabDialog.U6() : ((Number) ta7Var.getValue()).longValue();
                        long jU9 = ((Boolean) ta7Var2.getValue()).booleanValue() ? audioRoomPkSenderListTabDialog.U6() : ((Number) ta7Var.getValue()).longValue();
                        Bundle bundleD2 = pze.d(jU8, "roomId");
                        bundleD2.putLong("otherRoomId", jU9);
                        AudioRoomPkSenderListFragment audioRoomPkSenderListFragment2 = new AudioRoomPkSenderListFragment();
                        audioRoomPkSenderListFragment2.setArguments(bundleD2);
                        return y42.d(new AudioRoomPkSenderListFragment[]{audioRoomPkSenderListFragment, audioRoomPkSenderListFragment2});
                }
            }
        });
        final int i3 = 2;
        this.l = kotlin.a.b(new Function0(this) { // from class: mf0
            public final /* synthetic */ AudioRoomPkSenderListTabDialog b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i4 = i3;
                AudioRoomPkSenderListTabDialog audioRoomPkSenderListTabDialog = this.b;
                switch (i4) {
                    case 0:
                        Bundle arguments = audioRoomPkSenderListTabDialog.getArguments();
                        return Boolean.valueOf(arguments != null ? arguments.getBoolean("isInPkLeft") : true);
                    case 1:
                        Bundle arguments2 = audioRoomPkSenderListTabDialog.getArguments();
                        return Boolean.valueOf(arguments2 != null ? arguments2.getBoolean("isLeft") : true);
                    case 2:
                        Bundle arguments3 = audioRoomPkSenderListTabDialog.getArguments();
                        return Long.valueOf(arguments3 != null ? arguments3.getLong("roomId") : 0L);
                    case 3:
                        Bundle arguments4 = audioRoomPkSenderListTabDialog.getArguments();
                        return Long.valueOf(arguments4 != null ? arguments4.getLong("otherRoomId") : 0L);
                    default:
                        ta7 ta7Var = audioRoomPkSenderListTabDialog.m;
                        ta7 ta7Var2 = audioRoomPkSenderListTabDialog.j;
                        long jU6 = ((Boolean) ta7Var2.getValue()).booleanValue() ? audioRoomPkSenderListTabDialog.U6() : ((Number) ta7Var.getValue()).longValue();
                        long jU7 = !((Boolean) ta7Var2.getValue()).booleanValue() ? audioRoomPkSenderListTabDialog.U6() : ((Number) ta7Var.getValue()).longValue();
                        Bundle bundleD = pze.d(jU6, "roomId");
                        bundleD.putLong("otherRoomId", jU7);
                        AudioRoomPkSenderListFragment audioRoomPkSenderListFragment = new AudioRoomPkSenderListFragment();
                        audioRoomPkSenderListFragment.setArguments(bundleD);
                        long jU8 = !((Boolean) ta7Var2.getValue()).booleanValue() ? audioRoomPkSenderListTabDialog.U6() : ((Number) ta7Var.getValue()).longValue();
                        long jU9 = ((Boolean) ta7Var2.getValue()).booleanValue() ? audioRoomPkSenderListTabDialog.U6() : ((Number) ta7Var.getValue()).longValue();
                        Bundle bundleD2 = pze.d(jU8, "roomId");
                        bundleD2.putLong("otherRoomId", jU9);
                        AudioRoomPkSenderListFragment audioRoomPkSenderListFragment2 = new AudioRoomPkSenderListFragment();
                        audioRoomPkSenderListFragment2.setArguments(bundleD2);
                        return y42.d(new AudioRoomPkSenderListFragment[]{audioRoomPkSenderListFragment, audioRoomPkSenderListFragment2});
                }
            }
        });
        final int i4 = 3;
        this.m = kotlin.a.b(new Function0(this) { // from class: mf0
            public final /* synthetic */ AudioRoomPkSenderListTabDialog b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i5 = i4;
                AudioRoomPkSenderListTabDialog audioRoomPkSenderListTabDialog = this.b;
                switch (i5) {
                    case 0:
                        Bundle arguments = audioRoomPkSenderListTabDialog.getArguments();
                        return Boolean.valueOf(arguments != null ? arguments.getBoolean("isInPkLeft") : true);
                    case 1:
                        Bundle arguments2 = audioRoomPkSenderListTabDialog.getArguments();
                        return Boolean.valueOf(arguments2 != null ? arguments2.getBoolean("isLeft") : true);
                    case 2:
                        Bundle arguments3 = audioRoomPkSenderListTabDialog.getArguments();
                        return Long.valueOf(arguments3 != null ? arguments3.getLong("roomId") : 0L);
                    case 3:
                        Bundle arguments4 = audioRoomPkSenderListTabDialog.getArguments();
                        return Long.valueOf(arguments4 != null ? arguments4.getLong("otherRoomId") : 0L);
                    default:
                        ta7 ta7Var = audioRoomPkSenderListTabDialog.m;
                        ta7 ta7Var2 = audioRoomPkSenderListTabDialog.j;
                        long jU6 = ((Boolean) ta7Var2.getValue()).booleanValue() ? audioRoomPkSenderListTabDialog.U6() : ((Number) ta7Var.getValue()).longValue();
                        long jU7 = !((Boolean) ta7Var2.getValue()).booleanValue() ? audioRoomPkSenderListTabDialog.U6() : ((Number) ta7Var.getValue()).longValue();
                        Bundle bundleD = pze.d(jU6, "roomId");
                        bundleD.putLong("otherRoomId", jU7);
                        AudioRoomPkSenderListFragment audioRoomPkSenderListFragment = new AudioRoomPkSenderListFragment();
                        audioRoomPkSenderListFragment.setArguments(bundleD);
                        long jU8 = !((Boolean) ta7Var2.getValue()).booleanValue() ? audioRoomPkSenderListTabDialog.U6() : ((Number) ta7Var.getValue()).longValue();
                        long jU9 = ((Boolean) ta7Var2.getValue()).booleanValue() ? audioRoomPkSenderListTabDialog.U6() : ((Number) ta7Var.getValue()).longValue();
                        Bundle bundleD2 = pze.d(jU8, "roomId");
                        bundleD2.putLong("otherRoomId", jU9);
                        AudioRoomPkSenderListFragment audioRoomPkSenderListFragment2 = new AudioRoomPkSenderListFragment();
                        audioRoomPkSenderListFragment2.setArguments(bundleD2);
                        return y42.d(new AudioRoomPkSenderListFragment[]{audioRoomPkSenderListFragment, audioRoomPkSenderListFragment2});
                }
            }
        });
        final int i5 = 4;
        this.n = kotlin.a.b(new Function0(this) { // from class: mf0
            public final /* synthetic */ AudioRoomPkSenderListTabDialog b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i6 = i5;
                AudioRoomPkSenderListTabDialog audioRoomPkSenderListTabDialog = this.b;
                switch (i6) {
                    case 0:
                        Bundle arguments = audioRoomPkSenderListTabDialog.getArguments();
                        return Boolean.valueOf(arguments != null ? arguments.getBoolean("isInPkLeft") : true);
                    case 1:
                        Bundle arguments2 = audioRoomPkSenderListTabDialog.getArguments();
                        return Boolean.valueOf(arguments2 != null ? arguments2.getBoolean("isLeft") : true);
                    case 2:
                        Bundle arguments3 = audioRoomPkSenderListTabDialog.getArguments();
                        return Long.valueOf(arguments3 != null ? arguments3.getLong("roomId") : 0L);
                    case 3:
                        Bundle arguments4 = audioRoomPkSenderListTabDialog.getArguments();
                        return Long.valueOf(arguments4 != null ? arguments4.getLong("otherRoomId") : 0L);
                    default:
                        ta7 ta7Var = audioRoomPkSenderListTabDialog.m;
                        ta7 ta7Var2 = audioRoomPkSenderListTabDialog.j;
                        long jU6 = ((Boolean) ta7Var2.getValue()).booleanValue() ? audioRoomPkSenderListTabDialog.U6() : ((Number) ta7Var.getValue()).longValue();
                        long jU7 = !((Boolean) ta7Var2.getValue()).booleanValue() ? audioRoomPkSenderListTabDialog.U6() : ((Number) ta7Var.getValue()).longValue();
                        Bundle bundleD = pze.d(jU6, "roomId");
                        bundleD.putLong("otherRoomId", jU7);
                        AudioRoomPkSenderListFragment audioRoomPkSenderListFragment = new AudioRoomPkSenderListFragment();
                        audioRoomPkSenderListFragment.setArguments(bundleD);
                        long jU8 = !((Boolean) ta7Var2.getValue()).booleanValue() ? audioRoomPkSenderListTabDialog.U6() : ((Number) ta7Var.getValue()).longValue();
                        long jU9 = ((Boolean) ta7Var2.getValue()).booleanValue() ? audioRoomPkSenderListTabDialog.U6() : ((Number) ta7Var.getValue()).longValue();
                        Bundle bundleD2 = pze.d(jU8, "roomId");
                        bundleD2.putLong("otherRoomId", jU9);
                        AudioRoomPkSenderListFragment audioRoomPkSenderListFragment2 = new AudioRoomPkSenderListFragment();
                        audioRoomPkSenderListFragment2.setArguments(bundleD2);
                        return y42.d(new AudioRoomPkSenderListFragment[]{audioRoomPkSenderListFragment, audioRoomPkSenderListFragment2});
                }
            }
        });
    }

    public final long U6() {
        return ((Number) this.l.getValue()).longValue();
    }

    @Override // defpackage.n82
    public final void c(int i) {
        bn3 bn3Var = this.i;
        if (bn3Var != null) {
            bn3Var.h.setCurrentItem(i);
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
        int i = bn3.i;
        DataBinderMapperImpl dataBinderMapperImpl = r23.a;
        bn3 bn3Var = (bn3) hbe.inflateInternal(layoutInflater, R.layout.dialog_party_room_pk_sender_tab, viewGroup, false, (Object) null);
        bn3Var.getClass();
        this.i = bn3Var;
        View root = bn3Var.getRoot();
        root.getClass();
        return root;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpDialogFragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        AppFlowBus appFlowBus = AppFlowBus.INSTANCE;
        long jU6 = U6();
        ih7 ih7VarA = androidx.lifecycle.c.a(this);
        appFlowBus.initEvent("BUS_EVENT_ROOM_EVENT");
        CoroutineScopeExtKt.launchIo$default(ih7VarA, (dp2) null, new AudioRoomPkSenderListTabDialog$onCreate$$inlined$observeRoomEvent$1(jU6, null, this), 1, (Object) null);
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpDialogFragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        bn3 bn3Var = this.i;
        if (bn3Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        bn3Var.h.setAdapter(new te((Fragment) this, 1));
        bn3 bn3Var2 = this.i;
        if (bn3Var2 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        bn3Var2.h.setOffscreenPageLimit(2);
        bn3 bn3Var3 = this.i;
        if (bn3Var3 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        bn3Var3.h.registerOnPageChangeCallback(new nf0(this));
        bn3 bn3Var4 = this.i;
        if (bn3Var4 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        bn3Var4.c.setOnClickListener(new View.OnClickListener() { // from class: jf0
            public final void onClick(View view2) {
                this.a.dismiss();
            }
        });
        bn3 bn3Var5 = this.i;
        if (bn3Var5 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        bn3Var5.a.setOnClickListener(new View.OnClickListener() { // from class: kf0
            public final void onClick(View view2) {
                bn3 bn3Var6 = this.a.i;
                if (bn3Var6 != null) {
                    bn3Var6.h.setCurrentItem(0);
                } else {
                    Intrinsics.h("binding");
                    throw null;
                }
            }
        });
        bn3 bn3Var6 = this.i;
        if (bn3Var6 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        bn3Var6.b.setOnClickListener(new View.OnClickListener() { // from class: lf0
            public final void onClick(View view2) {
                bn3 bn3Var7 = this.a.i;
                if (bn3Var7 != null) {
                    bn3Var7.h.setCurrentItem(1);
                } else {
                    Intrinsics.h("binding");
                    throw null;
                }
            }
        });
        if (((Boolean) this.k.getValue()).booleanValue()) {
            return;
        }
        bn3 bn3Var7 = this.i;
        if (bn3Var7 != null) {
            bn3Var7.h.setCurrentItem(1);
        } else {
            Intrinsics.h("binding");
            throw null;
        }
    }
}