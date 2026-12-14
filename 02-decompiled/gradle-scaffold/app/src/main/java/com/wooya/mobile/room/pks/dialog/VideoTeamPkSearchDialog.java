package com.wooya.mobile.room.pks.dialog;

import com.wooya.mobile.R;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.lifecycle.c;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.tongdaxing.xchat_core.ext.CoroutineScopeExtKt;
import com.tongdaxing.xchat_core.manager.room.AppFlowBus;
import com.tongdaxing.xchat_core.manager.room.AvRoomVideoTeamPkData;
import com.tongdaxing.xchat_core.room.im.pks.RoomVideoPkUserBean;
import com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment;
import com.wooya.mobile.room.avroom.widget.msg.KeyBoardEditText;
import com.wooya.mobile.room.pks.adapter.PkTeamItemInfoAdapter;
import com.wooya.mobile.room.presenter.video.PkViewPresenter;
import com.wooya.mobile.ui.me.user.activity.UserInfoActivity;
import defpackage.b9e;
import defpackage.iy1;
import defpackage.ls8;
import defpackage.o66;
import defpackage.xrd;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;

@ev2(PkViewPresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: PK Leader vs Competitor
 * Detected Roles: PK Team Leader vs Challenger
 */
public final class VideoTeamPkSearchDialog extends BaseMvpListStatusDialogFragment<PkTeamItemInfoAdapter, o66, PkViewPresenter> implements o66 {
    public KeyBoardEditText f;
    public AppCompatTextView g;
    public final ta7 h = kotlin.a.a(LazyThreadSafetyMode.NONE, new c6e(7));
    public final ta7 i = kotlin.a.b(new b9e(this, 0));
    public boolean j;

    @Override // defpackage.o66
    public final void F2(RoomVideoPkUserBean roomVideoPkUserBean) {
        this.c.e(roomVideoPkUserBean.getUid());
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public final boolean U6() {
        return false;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public final boolean V6() {
        return false;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public final BaseQuickAdapter W6() {
        return new PkTeamItemInfoAdapter(this.j);
    }

    @Override // defpackage.o66
    public final void Z3(RoomVideoPkUserBean roomVideoPkUserBean) {
        this.c.e(roomVideoPkUserBean.getUid());
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public final void Z6() {
        KeyBoardEditText keyBoardEditText = this.f;
        if (keyBoardEditText != null) {
            keyBoardEditText.setOnEditorActionListener(new iy1(this, 15));
        }
        AppCompatTextView appCompatTextView = this.g;
        if (appCompatTextView != null) {
            appCompatTextView.setOnClickListener(new ls8(this, 9));
        }
        this.c.setOnItemClickListener(this);
        this.c.setOnItemChildClickListener(this);
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public final void a7(View view) {
        this.f = view.findViewById(R.id.input_edit);
        this.g = view.findViewById(R.id.tv_cancel);
        KeyBoardEditText keyBoardEditText = this.f;
        if (keyBoardEditText != null) {
            keyBoardEditText.requestFocus();
        }
    }

    @Override // defpackage.o66
    public final void h2(List list) {
        T6(list);
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        this.j = !AvRoomVideoTeamPkData.INSTANCE.isInPK();
        AppFlowBus appFlowBus = AppFlowBus.INSTANCE;
        long jLongValue = ((Number) this.i.getValue()).longValue();
        ih7 ih7VarA = c.a(this);
        appFlowBus.initEvent("BUS_EVENT_ROOM_EVENT");
        CoroutineScopeExtKt.launchIo$default(ih7VarA, (dp2) null, new VideoTeamPkSearchDialog$onCreateView$$inlined$observeRoomEvent$1(jLongValue, null, this), 1, (Object) null);
        return super.onCreateView(layoutInflater, viewGroup, bundle);
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment, com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final void onDestroyView() {
        ((Handler) this.h.getValue()).removeCallbacksAndMessages((Object) null);
        super.onDestroyView();
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        RoomVideoPkUserBean roomVideoPkUserBean;
        jm3 dialogManager;
        if (b7()) {
            return;
        }
        List data = this.c.getData();
        data.getClass();
        if (data.isEmpty() || i < 0 || i >= data.size()) {
            data = null;
        }
        if (data == null || (roomVideoPkUserBean = (RoomVideoPkUserBean) data.get(i)) == null || !roomVideoPkUserBean.canInvite() || (dialogManager = getDialogManager()) == null) {
            return;
        }
        dialogManager.m(getString(R.string.pk_prepared_start_invite_tips, new Object[]{roomVideoPkUserBean.getNick()}), true, new xrd(8, this, roomVideoPkUserBean));
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        RoomVideoPkUserBean roomVideoPkUserBean;
        if (b7()) {
            return;
        }
        List data = this.c.getData();
        data.getClass();
        if (data.isEmpty() || i < 0 || i >= data.size()) {
            data = null;
        }
        if (data == null || (roomVideoPkUserBean = (RoomVideoPkUserBean) data.get(i)) == null) {
            return;
        }
        int i2 = UserInfoActivity.x;
        Context contextRequireContext = requireContext();
        contextRequireContext.getClass();
        rv1.K(contextRequireContext, roomVideoPkUserBean.getUid());
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment, com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final int setContentLayout() {
        return R.layout.dialog_layout_team_pk_search;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final int setGravity() {
        return 80;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final boolean setOnTouchOutSideCancel() {
        return true;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final void setWindowLayout(Window window) {
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            if (attributes != null) {
                attributes.dimAmount = 0.0f;
            }
            window.setLayout(-1, -2);
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment, com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final void onLoadData() {
    }
}