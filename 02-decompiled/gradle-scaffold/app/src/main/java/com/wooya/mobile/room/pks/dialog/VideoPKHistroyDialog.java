package com.wooya.mobile.room.pks.dialog;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.wooya.mobile.base.fragment.BaseMvpDialogFragment;
import com.wooya.mobile.room.pks.dialog.VideoPKHistroyDialog;
import com.wooya.mobile.room.presenter.video.PkViewPresenter;
import defpackage.i5e;
import defpackage.o66;
import defpackage.uo3;
import defpackage.yac;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@ev2(PkViewPresenter.class)
public final class VideoPKHistroyDialog extends BaseMvpDialogFragment<o66, PkViewPresenter> implements o66 {
    public uo3 i;
    public final ta7 j;
    public final ta7 k;
    public final ArrayList l = new ArrayList();

    public VideoPKHistroyDialog() {
        final int i = 0;
        this.j = kotlin.a.b(new Function0(this) { // from class: h5e
            public final /* synthetic */ VideoPKHistroyDialog b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i2 = i;
                VideoPKHistroyDialog videoPKHistroyDialog = this.b;
                switch (i2) {
                    case 0:
                        Bundle arguments = videoPKHistroyDialog.getArguments();
                        return Long.valueOf(arguments != null ? arguments.getLong("uid", 0L) : 0L);
                    default:
                        Bundle arguments2 = videoPKHistroyDialog.getArguments();
                        return Long.valueOf(arguments2 != null ? arguments2.getLong("roomId", 0L) : 0L);
                }
            }
        });
        final int i2 = 1;
        this.k = kotlin.a.b(new Function0(this) { // from class: h5e
            public final /* synthetic */ VideoPKHistroyDialog b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i3 = i2;
                VideoPKHistroyDialog videoPKHistroyDialog = this.b;
                switch (i3) {
                    case 0:
                        Bundle arguments = videoPKHistroyDialog.getArguments();
                        return Long.valueOf(arguments != null ? arguments.getLong("uid", 0L) : 0L);
                    default:
                        Bundle arguments2 = videoPKHistroyDialog.getArguments();
                        return Long.valueOf(arguments2 != null ? arguments2.getLong("roomId", 0L) : 0L);
                }
            }
        });
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpDialogFragment
    public final int getRootLayoutId() {
        return 0;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpDialogFragment
    public final View onBindView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        uo3 uo3VarInflate = uo3.inflate(layoutInflater);
        uo3VarInflate.getClass();
        this.i = uo3VarInflate;
        if (uo3VarInflate != null) {
            return uo3VarInflate.a;
        }
        Intrinsics.h("binding");
        throw null;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpDialogFragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        return super.onCreateView(layoutInflater, viewGroup, bundle);
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpDialogFragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        uo3 uo3Var = this.i;
        if (uo3Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        uo3Var.b.setOnClickListener(new View.OnClickListener() { // from class: f5e
            public final void onClick(View view2) {
                uo3 uo3Var2 = this.a.i;
                if (uo3Var2 != null) {
                    uo3Var2.f.setCurrentItem(0);
                } else {
                    Intrinsics.h("binding");
                    throw null;
                }
            }
        });
        uo3 uo3Var2 = this.i;
        if (uo3Var2 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        uo3Var2.c.setOnClickListener(new View.OnClickListener() { // from class: g5e
            public final void onClick(View view2) {
                uo3 uo3Var3 = this.a.i;
                if (uo3Var3 != null) {
                    uo3Var3.f.setCurrentItem(1);
                } else {
                    Intrinsics.h("binding");
                    throw null;
                }
            }
        });
        uo3 uo3Var3 = this.i;
        if (uo3Var3 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        uo3Var3.f.registerOnPageChangeCallback(new i5e(this));
        VideoPK1V1HistroyFragment videoPK1V1HistroyFragmentE = getChildFragmentManager().E("f0");
        VideoPK1V1HistroyFragment videoPK1V1HistroyFragment = videoPK1V1HistroyFragmentE instanceof VideoPK1V1HistroyFragment ? videoPK1V1HistroyFragmentE : null;
        if (videoPK1V1HistroyFragment == null) {
            long jLongValue = ((Number) this.k.getValue()).longValue();
            videoPK1V1HistroyFragment = new VideoPK1V1HistroyFragment();
            Bundle bundle2 = new Bundle();
            bundle2.putLong("roomId", jLongValue);
            videoPK1V1HistroyFragment.setArguments(bundle2);
        }
        VideoPKTeamHistroyFragment videoPKTeamHistroyFragmentE = getChildFragmentManager().E("f1");
        VideoPKTeamHistroyFragment videoPKTeamHistroyFragment = videoPKTeamHistroyFragmentE instanceof VideoPKTeamHistroyFragment ? videoPKTeamHistroyFragmentE : null;
        if (videoPKTeamHistroyFragment == null) {
            long jLongValue2 = ((Number) this.j.getValue()).longValue();
            VideoPKTeamHistroyFragment videoPKTeamHistroyFragment2 = new VideoPKTeamHistroyFragment();
            Bundle bundle3 = new Bundle();
            bundle3.putLong("uid", jLongValue2);
            videoPKTeamHistroyFragment2.setArguments(bundle3);
            videoPKTeamHistroyFragment = videoPKTeamHistroyFragment2;
        }
        ArrayList arrayList = this.l;
        arrayList.add(videoPK1V1HistroyFragment);
        arrayList.add(videoPKTeamHistroyFragment);
        uo3 uo3Var4 = this.i;
        if (uo3Var4 != null) {
            uo3Var4.f.setAdapter(new yac((Fragment) this, 8));
        } else {
            Intrinsics.h("binding");
            throw null;
        }
    }
}