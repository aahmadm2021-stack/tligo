package com.wooya.mobile.room.roompk;

import com.wooya.mobile.R;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBinderMapperImpl;
import androidx.fragment.app.Fragment;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.wooya.mobile.base.fragment.BaseMvpDialogFragment;
import com.wooya.mobile.room.roompk.AudioRoomPkQuizRankListFragment;
import com.wooya.mobile.room.roompk.AudioRoomQuizRankListTabDialog;
import com.wooya.mobile.room.roompk.presenter.AudioRoomPkPresenter;
import defpackage.bn3;
import defpackage.fg0;
import defpackage.n82;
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
public final class AudioRoomQuizRankListTabDialog extends BaseMvpDialogFragment<o46, AudioRoomPkPresenter> implements o46, n82 {
    public bn3 i;
    public final ta7 j;
    public final ta7 k;
    public final ta7 l;

    public AudioRoomQuizRankListTabDialog() {
        final int i = 0;
        this.j = kotlin.a.b(new Function0(this) { // from class: eg0
            public final /* synthetic */ AudioRoomQuizRankListTabDialog b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i2 = i;
                AudioRoomQuizRankListTabDialog audioRoomQuizRankListTabDialog = this.b;
                switch (i2) {
                    case 0:
                        Bundle arguments = audioRoomQuizRankListTabDialog.getArguments();
                        return Boolean.valueOf(arguments != null ? arguments.getBoolean("isLeft") : true);
                    case 1:
                        Bundle arguments2 = audioRoomQuizRankListTabDialog.getArguments();
                        return Integer.valueOf(arguments2 != null ? arguments2.getInt("pkId") : 0);
                    default:
                        ta7 ta7Var = audioRoomQuizRankListTabDialog.k;
                        int iIntValue = ((Number) ta7Var.getValue()).intValue();
                        Bundle bundle = new Bundle();
                        bundle.putInt("pkId", iIntValue);
                        bundle.putBoolean("isLeft", true);
                        AudioRoomPkQuizRankListFragment audioRoomPkQuizRankListFragment = new AudioRoomPkQuizRankListFragment();
                        audioRoomPkQuizRankListFragment.setArguments(bundle);
                        int iIntValue2 = ((Number) ta7Var.getValue()).intValue();
                        Bundle bundle2 = new Bundle();
                        bundle2.putInt("pkId", iIntValue2);
                        bundle2.putBoolean("isLeft", false);
                        AudioRoomPkQuizRankListFragment audioRoomPkQuizRankListFragment2 = new AudioRoomPkQuizRankListFragment();
                        audioRoomPkQuizRankListFragment2.setArguments(bundle2);
                        return y42.d(new AudioRoomPkQuizRankListFragment[]{audioRoomPkQuizRankListFragment, audioRoomPkQuizRankListFragment2});
                }
            }
        });
        final int i2 = 1;
        this.k = kotlin.a.b(new Function0(this) { // from class: eg0
            public final /* synthetic */ AudioRoomQuizRankListTabDialog b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i3 = i2;
                AudioRoomQuizRankListTabDialog audioRoomQuizRankListTabDialog = this.b;
                switch (i3) {
                    case 0:
                        Bundle arguments = audioRoomQuizRankListTabDialog.getArguments();
                        return Boolean.valueOf(arguments != null ? arguments.getBoolean("isLeft") : true);
                    case 1:
                        Bundle arguments2 = audioRoomQuizRankListTabDialog.getArguments();
                        return Integer.valueOf(arguments2 != null ? arguments2.getInt("pkId") : 0);
                    default:
                        ta7 ta7Var = audioRoomQuizRankListTabDialog.k;
                        int iIntValue = ((Number) ta7Var.getValue()).intValue();
                        Bundle bundle = new Bundle();
                        bundle.putInt("pkId", iIntValue);
                        bundle.putBoolean("isLeft", true);
                        AudioRoomPkQuizRankListFragment audioRoomPkQuizRankListFragment = new AudioRoomPkQuizRankListFragment();
                        audioRoomPkQuizRankListFragment.setArguments(bundle);
                        int iIntValue2 = ((Number) ta7Var.getValue()).intValue();
                        Bundle bundle2 = new Bundle();
                        bundle2.putInt("pkId", iIntValue2);
                        bundle2.putBoolean("isLeft", false);
                        AudioRoomPkQuizRankListFragment audioRoomPkQuizRankListFragment2 = new AudioRoomPkQuizRankListFragment();
                        audioRoomPkQuizRankListFragment2.setArguments(bundle2);
                        return y42.d(new AudioRoomPkQuizRankListFragment[]{audioRoomPkQuizRankListFragment, audioRoomPkQuizRankListFragment2});
                }
            }
        });
        final int i3 = 2;
        this.l = kotlin.a.b(new Function0(this) { // from class: eg0
            public final /* synthetic */ AudioRoomQuizRankListTabDialog b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i4 = i3;
                AudioRoomQuizRankListTabDialog audioRoomQuizRankListTabDialog = this.b;
                switch (i4) {
                    case 0:
                        Bundle arguments = audioRoomQuizRankListTabDialog.getArguments();
                        return Boolean.valueOf(arguments != null ? arguments.getBoolean("isLeft") : true);
                    case 1:
                        Bundle arguments2 = audioRoomQuizRankListTabDialog.getArguments();
                        return Integer.valueOf(arguments2 != null ? arguments2.getInt("pkId") : 0);
                    default:
                        ta7 ta7Var = audioRoomQuizRankListTabDialog.k;
                        int iIntValue = ((Number) ta7Var.getValue()).intValue();
                        Bundle bundle = new Bundle();
                        bundle.putInt("pkId", iIntValue);
                        bundle.putBoolean("isLeft", true);
                        AudioRoomPkQuizRankListFragment audioRoomPkQuizRankListFragment = new AudioRoomPkQuizRankListFragment();
                        audioRoomPkQuizRankListFragment.setArguments(bundle);
                        int iIntValue2 = ((Number) ta7Var.getValue()).intValue();
                        Bundle bundle2 = new Bundle();
                        bundle2.putInt("pkId", iIntValue2);
                        bundle2.putBoolean("isLeft", false);
                        AudioRoomPkQuizRankListFragment audioRoomPkQuizRankListFragment2 = new AudioRoomPkQuizRankListFragment();
                        audioRoomPkQuizRankListFragment2.setArguments(bundle2);
                        return y42.d(new AudioRoomPkQuizRankListFragment[]{audioRoomPkQuizRankListFragment, audioRoomPkQuizRankListFragment2});
                }
            }
        });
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
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        bn3 bn3Var = this.i;
        if (bn3Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        bn3Var.g.setText(R.string.audio_pk_quiz_rank_title);
        bn3 bn3Var2 = this.i;
        if (bn3Var2 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        bn3Var2.f.setText(R.string.audio_pk_quiz_rank_title2);
        bn3 bn3Var3 = this.i;
        if (bn3Var3 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        CommonViewExtKt.setVisible(bn3Var3.f);
        bn3 bn3Var4 = this.i;
        if (bn3Var4 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        bn3Var4.h.setAdapter(new te((Fragment) this, 3));
        bn3 bn3Var5 = this.i;
        if (bn3Var5 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        bn3Var5.h.setOffscreenPageLimit(2);
        bn3 bn3Var6 = this.i;
        if (bn3Var6 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        bn3Var6.h.registerOnPageChangeCallback(new fg0(this));
        bn3 bn3Var7 = this.i;
        if (bn3Var7 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        bn3Var7.c.setOnClickListener(new View.OnClickListener() { // from class: bg0
            public final void onClick(View view2) {
                this.a.dismiss();
            }
        });
        bn3 bn3Var8 = this.i;
        if (bn3Var8 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        bn3Var8.a.setOnClickListener(new View.OnClickListener() { // from class: cg0
            public final void onClick(View view2) {
                bn3 bn3Var9 = this.a.i;
                if (bn3Var9 != null) {
                    bn3Var9.h.setCurrentItem(0);
                } else {
                    Intrinsics.h("binding");
                    throw null;
                }
            }
        });
        bn3 bn3Var9 = this.i;
        if (bn3Var9 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        bn3Var9.b.setOnClickListener(new View.OnClickListener() { // from class: dg0
            public final void onClick(View view2) {
                bn3 bn3Var10 = this.a.i;
                if (bn3Var10 != null) {
                    bn3Var10.h.setCurrentItem(1);
                } else {
                    Intrinsics.h("binding");
                    throw null;
                }
            }
        });
        if (((Boolean) this.j.getValue()).booleanValue()) {
            return;
        }
        bn3 bn3Var10 = this.i;
        if (bn3Var10 != null) {
            bn3Var10.h.setCurrentItem(1);
        } else {
            Intrinsics.h("binding");
            throw null;
        }
    }
}