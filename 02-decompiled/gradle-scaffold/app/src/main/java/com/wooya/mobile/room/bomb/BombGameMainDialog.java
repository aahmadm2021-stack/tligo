package com.wooya.mobile.room.bomb;

import com.wooya.mobile.R;

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.compose.ui.platform.ComposeView;
import com.tongdaxing.xchat_core.ext.CoroutineScopeExtKt;
import com.tongdaxing.xchat_core.manager.room.AppFlowBus;
import com.wooya.mobile.base.fragment.BaseMvpDialogFragment;
import com.wooya.mobile.presenter.egg.IPlantBeanView;
import com.wooya.mobile.presenter.egg.PlantBeanPresenter;
import defpackage.i43;
import kotlin.Metadata;

@ev2(PlantBeanPresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Bomb / LuckyBox Trigger & Claim
 * Detected Roles: Bomb / LuckyBox / Red-Packet Mechanics
 */
public final class BombGameMainDialog extends BaseMvpDialogFragment<IPlantBeanView, PlantBeanPresenter> implements IPlantBeanView {
    public long i = -1111;
    public int j = 1;
    public int k = -1;
    public double l;
    public com.wooya.mobile.room.bomb.viewmodel.a m;

    @Override // com.wooya.mobile.base.fragment.BaseMvpDialogFragment
    public final int getRootLayoutId() {
        return 0;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpDialogFragment
    public final View onBindView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        Context contextRequireContext = requireContext();
        contextRequireContext.getClass();
        ComposeView composeView = new ComposeView(contextRequireContext, (AttributeSet) null, 6);
        nh7 viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        composeView.setViewCompositionStrategy(new e3c(viewLifecycleOwner.getLifecycle()));
        composeView.setContent(new androidx.compose.runtime.internal.a(1981238120, true, new i43(10, this, composeView)));
        return composeView;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpDialogFragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.j = arguments.getInt("level");
            this.i = arguments.getLong("roomId");
            this.k = arguments.getInt("blastGrade");
            this.l = arguments.getDouble("rocketWater");
        }
        AppFlowBus appFlowBus = AppFlowBus.INSTANCE;
        long j = this.i;
        ih7 ih7VarA = androidx.lifecycle.c.a(this);
        appFlowBus.initEvent("BUS_EVENT_ROOM_EVENT");
        CoroutineScopeExtKt.launchIo$default(ih7VarA, (dp2) null, new BombGameMainDialog$onCreate$$inlined$observeRoomEvent$1(j, null, this), 1, (Object) null);
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpDialogFragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        Dialog dialog = getDialog();
        dialog.getClass();
        Window window = dialog.getWindow();
        window.getClass();
        View viewOnBindView = onBindView(layoutInflater, (ViewGroup) window.findViewById(R.id.content));
        window.setLayout(-1, -1);
        window.setBackgroundDrawable(new ColorDrawable(0));
        window.setWindowAnimations(R.style.WindowBottomAnimationStyle);
        window.setGravity(80);
        return viewOnBindView;
    }
}