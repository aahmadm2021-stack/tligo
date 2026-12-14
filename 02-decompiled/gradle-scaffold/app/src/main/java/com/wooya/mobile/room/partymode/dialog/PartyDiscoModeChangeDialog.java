package com.wooya.mobile.room.partymode.dialog;

import com.wooya.mobile.R;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.juxiao.androidx.widget.DrawableTextView;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.room.bean.RoomInfo;
import com.wooya.mobile.base.fragment.BaseMvpDialogFragment;
import com.wooya.mobile.room.partymode.dialog.PartyDiscoModeChangeDialog;
import com.wooya.mobile.room.partymode.presenter.PartyModePresenter;
import com.wooya.mobile.room.partymode.presenter.PartyModePresenter$saveBasePartyMode$1;
import defpackage.n66;
import defpackage.qm3;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

@ev2(PartyModePresenter.class)
public final class PartyDiscoModeChangeDialog extends BaseMvpDialogFragment<n66, PartyModePresenter> implements n66 {
    public qm3 i;
    public int j;
    public int k;
    public final Map l = kotlin.collections.b.f(new Pair[]{new Pair(1, new int[]{7, 12, 17}), new Pair(2, new int[]{5, 10, 15}), new Pair(3, new int[]{5, 10, 15})});

    public final void U6(int i) {
        this.k = i;
        qm3 qm3Var = this.i;
        if (qm3Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        CommonViewExtKt.visible(qm3Var.g, i == 1);
        qm3 qm3Var2 = this.i;
        if (qm3Var2 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        CommonViewExtKt.visible(qm3Var2.h, i == 2);
        qm3 qm3Var3 = this.i;
        if (qm3Var3 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        CommonViewExtKt.visible(qm3Var3.i, i == 3);
        qm3 qm3Var4 = this.i;
        if (qm3Var4 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        qm3Var4.m.setTextColor(i == 1 ? -1 : Integer.MIN_VALUE);
        qm3 qm3Var5 = this.i;
        if (qm3Var5 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        qm3Var5.n.setTextColor(i == 2 ? -1 : Integer.MIN_VALUE);
        qm3 qm3Var6 = this.i;
        if (qm3Var6 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        qm3Var6.o.setTextColor(i == 3 ? -1 : Integer.MIN_VALUE);
        qm3 qm3Var7 = this.i;
        if (qm3Var7 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        DrawableTextView drawableTextView = qm3Var7.b;
        Integer numValueOf = Integer.valueOf(i);
        Map map = this.l;
        int[] iArr = (int[]) map.get(numValueOf);
        drawableTextView.setText(getString(R.string.room_mode_seat_count, new Object[]{String.valueOf(iArr != null ? n50.z(0, iArr) : null)}));
        qm3 qm3Var8 = this.i;
        if (qm3Var8 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        DrawableTextView drawableTextView2 = qm3Var8.c;
        int[] iArr2 = (int[]) map.get(Integer.valueOf(i));
        drawableTextView2.setText(getString(R.string.room_mode_seat_count, new Object[]{String.valueOf(iArr2 != null ? n50.z(1, iArr2) : null)}));
        qm3 qm3Var9 = this.i;
        if (qm3Var9 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        DrawableTextView drawableTextView3 = qm3Var9.d;
        int[] iArr3 = (int[]) map.get(Integer.valueOf(i));
        drawableTextView3.setText(getString(R.string.room_mode_seat_count, new Object[]{String.valueOf(iArr3 != null ? n50.z(2, iArr3) : null)}));
    }

    public final void V6(int i) {
        this.j = i;
        qm3 qm3Var = this.i;
        if (qm3Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        qm3Var.b.setTextColor(i == 0 ? -11656191 : -2130706433);
        qm3 qm3Var2 = this.i;
        if (qm3Var2 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        qm3Var2.c.setTextColor(i == 1 ? -11656191 : -2130706433);
        qm3 qm3Var3 = this.i;
        if (qm3Var3 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        qm3Var3.d.setTextColor(i == 2 ? -11656191 : -2130706433);
        qm3 qm3Var4 = this.i;
        if (qm3Var4 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        qm3Var4.b.changeGradientColor(i == 0 ? new int[]{-8448, -350720} : new int[]{352321535, 352321535});
        qm3 qm3Var5 = this.i;
        if (qm3Var5 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        qm3Var5.c.changeGradientColor(i == 1 ? new int[]{-8448, -350720} : new int[]{352321535, 352321535});
        qm3 qm3Var6 = this.i;
        if (qm3Var6 != null) {
            qm3Var6.d.changeGradientColor(i == 2 ? new int[]{-8448, -350720} : new int[]{352321535, 352321535});
        } else {
            Intrinsics.h("binding");
            throw null;
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpDialogFragment
    public final int getRootLayoutId() {
        return 0;
    }

    @Override // defpackage.n66
    public final void m1() {
        dismiss();
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpDialogFragment
    public final View onBindView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        qm3 qm3VarBind = qm3.bind(layoutInflater.inflate(R.layout.dialog_party_disco_mode_change, viewGroup, false));
        qm3VarBind.getClass();
        this.i = qm3VarBind;
        FrameLayout frameLayout = qm3VarBind.a;
        frameLayout.getClass();
        return frameLayout;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpDialogFragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        RoomInfo currentRoomInfo = AvRoomDataManager.get().getCurrentRoomInfo();
        int i = 1;
        int subMode = currentRoomInfo != null ? currentRoomInfo.getSubMode() : 1;
        RoomInfo currentRoomInfo2 = AvRoomDataManager.get().getCurrentRoomInfo();
        int micNum = (currentRoomInfo2 != null ? currentRoomInfo2.getMicNum() : 1) - 1;
        qm3 qm3Var = this.i;
        if (qm3Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        qm3Var.j.setOnClickListener(new View.OnClickListener() { // from class: sm9
            public final void onClick(View view2) {
                this.a.U6(1);
            }
        });
        qm3 qm3Var2 = this.i;
        if (qm3Var2 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        qm3Var2.k.setOnClickListener(new View.OnClickListener() { // from class: tm9
            public final void onClick(View view2) {
                this.a.U6(2);
            }
        });
        qm3 qm3Var3 = this.i;
        if (qm3Var3 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        qm3Var3.l.setOnClickListener(new View.OnClickListener() { // from class: um9
            public final void onClick(View view2) {
                this.a.U6(3);
            }
        });
        qm3 qm3Var4 = this.i;
        if (qm3Var4 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        qm3Var4.b.setOnClickListener(new View.OnClickListener() { // from class: vm9
            public final void onClick(View view2) {
                this.a.V6(0);
            }
        });
        qm3 qm3Var5 = this.i;
        if (qm3Var5 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        qm3Var5.c.setOnClickListener(new View.OnClickListener() { // from class: wm9
            public final void onClick(View view2) {
                this.a.V6(1);
            }
        });
        qm3 qm3Var6 = this.i;
        if (qm3Var6 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        qm3Var6.d.setOnClickListener(new View.OnClickListener() { // from class: xm9
            public final void onClick(View view2) {
                this.a.V6(2);
            }
        });
        qm3 qm3Var7 = this.i;
        if (qm3Var7 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        qm3Var7.e.setOnClickListener(new View.OnClickListener() { // from class: ym9
            public final void onClick(View view2) {
                this.a.dismiss();
            }
        });
        qm3 qm3Var8 = this.i;
        if (qm3Var8 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        qm3Var8.f.setOnClickListener(new View.OnClickListener() { // from class: zm9
            public final void onClick(View view2) {
                Integer numZ;
                RoomInfo currentRoomInfo3 = AvRoomDataManager.get().getCurrentRoomInfo();
                int subMode2 = currentRoomInfo3 != null ? currentRoomInfo3.getSubMode() : 1;
                RoomInfo currentRoomInfo4 = AvRoomDataManager.get().getCurrentRoomInfo();
                int micNum2 = (currentRoomInfo4 != null ? currentRoomInfo4.getMicNum() : 1) - 1;
                PartyDiscoModeChangeDialog partyDiscoModeChangeDialog = this.a;
                int[] iArr = (int[]) partyDiscoModeChangeDialog.l.get(Integer.valueOf(partyDiscoModeChangeDialog.k));
                int iIntValue = (iArr == null || (numZ = n50.z(partyDiscoModeChangeDialog.j, iArr)) == null) ? 1 : numZ.intValue();
                if (subMode2 == partyDiscoModeChangeDialog.k && micNum2 == iIntValue) {
                    partyDiscoModeChangeDialog.dismiss();
                    return;
                }
                PartyModePresenter mvpPresenter = partyDiscoModeChangeDialog.getMvpPresenter();
                if (mvpPresenter != null) {
                    RoomInfo currentRoomInfo5 = AvRoomDataManager.get().getCurrentRoomInfo();
                    if (currentRoomInfo5 != null) {
                        currentRoomInfo5.getRoomId();
                    }
                    int i2 = iIntValue + 1;
                    mvpPresenter.a.r(3, partyDiscoModeChangeDialog.k, i2, new PartyModePresenter$saveBasePartyMode$1(3, mvpPresenter, i2));
                }
                jm3 dialogManager = partyDiscoModeChangeDialog.getDialogManager();
                if (dialogManager != null) {
                    dialogManager.p();
                }
            }
        });
        if (micNum <= 7) {
            i = 0;
        } else if (micNum > 12) {
            i = 2;
        }
        this.j = i;
        U6(subMode);
        V6(this.j);
    }
}