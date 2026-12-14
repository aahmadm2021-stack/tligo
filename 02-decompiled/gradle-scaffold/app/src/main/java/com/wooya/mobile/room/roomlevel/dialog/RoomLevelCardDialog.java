package com.wooya.mobile.room.roomlevel.dialog;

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
import android.widget.FrameLayout;
import androidx.compose.ui.platform.ComposeView;
import androidx.lifecycle.c;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.tongdaxing.erban.libcommon.widget.dialog.CommonSelectPopupDialog;
import com.tongdaxing.xchat_core.ext.CoroutineScopeExtKt;
import com.tongdaxing.xchat_core.manager.room.AppFlowBus;
import com.tongdaxing.xchat_core.share.ShareRoomCardInfo;
import com.tongdaxing.xchat_core.user.bean.user.UserInfo;
import com.tongdaxing.xchat_core.user.core.user.IUserCore;
import com.wooya.mobile.base.fragment.BaseBottomSheetDialogFragment;
import com.wooya.mobile.room.roomlevel.viewmodel.b;
import com.wooya.mobile.ui.me.user.activity.ShareToFansActivity;
import com.wooya.mobile.ui.me.user.activity.ShareToFriendsActivity;
import com.wooya.mobile.ui.widget.dialog.d;
import defpackage.dz7;
import defpackage.fxd;
import defpackage.gza;
import defpackage.ksb;
import defpackage.qsb;
import defpackage.sb0;
import java.util.ArrayList;
import kotlin.Metadata;

public final class RoomLevelCardDialog extends BaseBottomSheetDialogFragment implements arb {
    public CommonSelectPopupDialog c;
    public b d;
    public final fxd e = new fxd();
    public long f;
    public jm3 g;
    public d h;
    public sb0 i;

    public final void E3() {
        b bVar = this.d;
        if (bVar != null) {
            qfa qfaVar = bVar.h;
            int i = ShareToFansActivity.l;
            Context contextRequireContext = requireContext();
            contextRequireContext.getClass();
            long j = bVar.a;
            int i2 = bVar.c;
            UserInfo cacheLoginUserInfo = fo2.c(IUserCore.class).getCacheLoginUserInfo();
            ksb.a(contextRequireContext, new ShareRoomCardInfo(j, i2, cacheLoginUserInfo != null ? cacheLoginUserInfo.nick : null, ((gza) qfaVar.a.getValue()).b, ((gza) qfaVar.a.getValue()).c, ((gza) qfaVar.a.getValue()).e));
        }
    }

    public final void H5() {
        b bVar = this.d;
        if (bVar != null) {
            qfa qfaVar = bVar.h;
            int i = ShareToFriendsActivity.l;
            Context contextRequireContext = requireContext();
            contextRequireContext.getClass();
            long j = bVar.a;
            int i2 = bVar.c;
            UserInfo cacheLoginUserInfo = fo2.c(IUserCore.class).getCacheLoginUserInfo();
            qsb.a(contextRequireContext, new ShareRoomCardInfo(j, i2, cacheLoginUserInfo != null ? cacheLoginUserInfo.nick : null, ((gza) qfaVar.a.getValue()).b, ((gza) qfaVar.a.getValue()).c, ((gza) qfaVar.a.getValue()).e));
        }
    }

    public final void U6(int i) {
        int i2;
        if (i == 1) {
            i2 = R.string.room_operate_reset_cover_sure;
        } else if (i != 2) {
            i2 = i != 3 ? R.string.userinfo_operate_reset_tip : R.string.room_operate_reset_info_sure;
        } else {
            i2 = R.string.room_operate_reset_title_sure;
        }
        ArrayList arrayList = CommonSelectPopupDialog.k;
        CommonSelectPopupDialog commonSelectPopupDialogW = gw6.W(i2, new ajf(this, i, 19));
        this.c = commonSelectPopupDialogW;
        commonSelectPopupDialogW.show(getChildFragmentManager(), "CommonSelectPopupDialog");
    }

    public final int getTheme() {
        return R.style.TransparentBottomSheetDialogTheme;
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        Context contextRequireContext = requireContext();
        contextRequireContext.getClass();
        ComposeView composeView = new ComposeView(contextRequireContext, (AttributeSet) null, 6);
        composeView.setBackgroundColor(0);
        nh7 viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        composeView.setViewCompositionStrategy(new e3c(viewLifecycleOwner.getLifecycle()));
        composeView.setContent(new androidx.compose.runtime.internal.a(-700042136, true, new dz7(this, 22)));
        return composeView;
    }

    @Override // com.wooya.mobile.base.fragment.BaseBottomSheetDialogFragment
    public final void onDestroyView() {
        this.i = null;
        super.onDestroyView();
    }

    @Override // com.wooya.mobile.base.fragment.BaseBottomSheetDialogFragment
    public final void onStart() {
        super.onStart();
        Dialog dialog = getDialog();
        Window window = dialog != null ? dialog.getWindow() : null;
        if (window != null) {
            window.setLayout(-1, -1);
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
        if (getDialog() != null) {
            Dialog dialog2 = getDialog();
            View viewFindViewById = dialog2 != null ? dialog2.findViewById(R.id.design_bottom_sheet) : null;
            FrameLayout frameLayout = viewFindViewById instanceof FrameLayout ? (FrameLayout) viewFindViewById : null;
            if (frameLayout == null) {
                return;
            }
            BottomSheetBehavior.C(frameLayout).M((n10.O(requireContext()) * 640) / 375);
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseBottomSheetDialogFragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        Bundle arguments = getArguments();
        long j = arguments != null ? arguments.getLong("roomId") : -1L;
        this.f = j;
        AppFlowBus appFlowBus = AppFlowBus.INSTANCE;
        ih7 ih7VarA = c.a(this);
        appFlowBus.initEvent("BUS_EVENT_ROOM_EVENT");
        CoroutineScopeExtKt.launchIo$default(ih7VarA, (dp2) null, new RoomLevelCardDialog$onViewCreated$$inlined$observeRoomEvent$1(j, null, this), 1, (Object) null);
    }
}