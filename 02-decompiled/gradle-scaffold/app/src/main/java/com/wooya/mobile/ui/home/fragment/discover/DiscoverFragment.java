package com.wooya.mobile.ui.home.fragment.discover;

import com.wooya.mobile.R;

import android.content.Context;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.compose.ui.platform.ComposeView;
import com.tongdaxing.xchat_core.AppGlobalVariable;
import com.tongdaxing.xchat_core.BaseMvpPresenter;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.room.bean.RoomInfo;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.wooya.mobile.base.fragment.BaseMvpFragment;
import com.wooya.mobile.ui.dynamic.fragment.DynamicListFragment;
import com.wooya.mobile.ui.home.fragment.BaseThemeFragment;
import com.wooya.mobile.ui.home.fragment.discover.viewmodel.DiscoverViewModel;
import defpackage.a82;
import defpackage.b63;
import defpackage.cq3;
import defpackage.fq3;
import defpackage.mxa;
import defpackage.vb5;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@ev2(BaseMvpPresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Self / Owner Perspective
 * Detected Roles: Self / Owner View
 * Self / Owner View Signals: getCurrentUserId
 */
public final class DiscoverFragment extends BaseThemeFragment<h66, BaseMvpPresenter<h66>> implements h66 {
    public DynamicListFragment c;
    public DiscoverViewModel d;
    public vb5 e;
    public boolean f;

    public final void N4() {
        DynamicListFragment dynamicListFragment;
        if (isAdded() && ((BaseMvpFragment) this).isCreateView && (dynamicListFragment = this.c) != null) {
            dynamicListFragment.N4();
        }
    }

    public final void S6() {
        RoomInfo currentRoomInfo = AvRoomDataManager.get().getCurrentRoomInfo();
        if (currentRoomInfo == null || !currentRoomInfo.isAudioLiveRoom()) {
            Context contextRequireContext = requireContext();
            contextRequireContext.getClass();
            mxa.d(contextRequireContext, getMvpPresenter().getCurrentUserId(), 6, UiStateKt.toastDefault, false, UiStateKt.toastDefault, UiStateKt.toastDefault, false, 0, 0, 0, null, null, false, null, 32256);
        } else {
            jm3 dialogManager = getDialogManager();
            if (dialogManager != null) {
                dialogManager.m(getString(R.string.audio_minimize_open_live_preview_tips), true, new cq3(0, currentRoomInfo, this));
            }
        }
    }

    public final int getRootLayoutId() {
        return 0;
    }

    public final View onBindView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        vb5 vb5VarBind = vb5.bind(layoutInflater.inflate(R.layout.fragment_discover, viewGroup, false));
        vb5VarBind.getClass();
        this.e = vb5VarBind;
        vb5VarBind.d.setOnRefreshListener(new fq3(this, 0));
        vb5 vb5Var = this.e;
        if (vb5Var == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        FrameLayout frameLayout = vb5Var.c;
        Context contextRequireContext = requireContext();
        contextRequireContext.getClass();
        ComposeView composeView = new ComposeView(contextRequireContext, (AttributeSet) null, 6);
        nh7 viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        composeView.setViewCompositionStrategy(new e3c(viewLifecycleOwner.getLifecycle()));
        composeView.setContent(new androidx.compose.runtime.internal.a(-1174464833, true, new a82(this, 16)));
        frameLayout.addView(composeView);
        LinearLayout linearLayout = vb5VarBind.a;
        linearLayout.getClass();
        return linearLayout;
    }

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getChildFragmentManager().g0("DynamicListFragment_RESULT", this, new b63(this, 3));
    }

    public final void onDestroy() {
        DiscoverViewModel discoverViewModel = this.d;
        if (discoverViewModel != null) {
            getLifecycle().b(discoverViewModel);
        }
        super/*com.hule.core.mvp.base.AbstractMvpFragment*/.onDestroy();
    }

    public final void onHiddenChanged(boolean z) {
        super/*androidx.fragment.app.Fragment*/.onHiddenChanged(z);
        DiscoverViewModel discoverViewModel = this.d;
        if (discoverViewModel != null) {
            discoverViewModel.m = z;
            discoverViewModel.e();
        }
    }

    public final void onResume() {
        super/*com.hule.core.mvp.base.AbstractMvpFragment*/.onResume();
        Bundle arguments = getArguments();
        if (arguments != null) {
            arguments.getBoolean("preview", false);
        }
    }

    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        if (AppGlobalVariable.INSTANCE.showDynamic()) {
            this.f = true;
            vb5 vb5Var = this.e;
            if (vb5Var == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            ViewGroup.MarginLayoutParams layoutParams = vb5Var.b.getLayoutParams();
            layoutParams.getClass();
            layoutParams.height = n10.N(requireContext());
            vb5 vb5Var2 = this.e;
            if (vb5Var2 != null) {
                vb5Var2.b.requestLayout();
            } else {
                Intrinsics.h("_binding");
                throw null;
            }
        }
    }
}