package com.wooya.mobile.room.avroom.dialog.contribute;

import com.wooya.mobile.R;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.tongdaxing.xchat_core.rank.RankItemInfo;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment;
import com.wooya.mobile.room.avroom.adapter.multi.RoomContributeRankListAdapter;
import com.wooya.mobile.room.presenter.video.PkViewPresenter;
import com.wooya.mobile.ui.me.user.activity.UserInfoActivity;
import defpackage.mxa;
import defpackage.o66;
import java.util.List;
import kotlin.Metadata;

@ev2(PkViewPresenter.class)
public final class RoomContributeListDialog extends BaseMvpListStatusDialogFragment<RoomContributeRankListAdapter, o66, PkViewPresenter> implements o66 {
    public String f = UiStateKt.toastDefault;
    public String g = UiStateKt.toastDefault;
    public boolean h;

    @Override // com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public final BaseQuickAdapter W6() {
        return new RoomContributeRankListAdapter();
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public final void X6() {
        PkViewPresenter mvpPresenter = getMvpPresenter();
        if (mvpPresenter != null) {
            mvpPresenter.a(this.e, this.f, this.g, this.h);
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public final void Z6() {
        ((RoomContributeRankListAdapter) this.c).setOnItemClickListener(this);
        ((RoomContributeRankListAdapter) this.c).setOnItemChildClickListener(this);
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public final void c7() {
        PkViewPresenter mvpPresenter = getMvpPresenter();
        if (mvpPresenter != null) {
            mvpPresenter.a(this.e, this.f, this.g, this.h);
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public final void d7() {
        PkViewPresenter mvpPresenter = getMvpPresenter();
        if (mvpPresenter != null) {
            mvpPresenter.a(this.e, this.f, this.g, this.h);
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final void initArguments(Bundle bundle) {
        bundle.getClass();
        this.h = bundle.getBoolean("IS_MULTI", false);
        String string = bundle.getString("QUERY_UID", UiStateKt.toastDefault);
        string.getClass();
        this.g = string;
        String string2 = bundle.getString("ROOM_ID", UiStateKt.toastDefault);
        string2.getClass();
        this.f = string2;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        RankItemInfo rankItemInfo;
        List data = ((RoomContributeRankListAdapter) this.c).getData();
        data.getClass();
        if (data.isEmpty() || i < 0 || i >= data.size()) {
            data = null;
        }
        if (data == null || (rankItemInfo = (RankItemInfo) data.get(i)) == null) {
            return;
        }
        if (rankItemInfo.isRoomOpenFlag()) {
            Context contextRequireContext = requireContext();
            contextRequireContext.getClass();
            mxa.o(contextRequireContext, rankItemInfo.getUid(), rankItemInfo.getLivingRoomType(), rankItemInfo.getAvatar(), 0, 112);
        } else {
            int i2 = UserInfoActivity.x;
            Context contextRequireContext2 = requireContext();
            contextRequireContext2.getClass();
            rv1.K(contextRequireContext2, rankItemInfo.getUid());
        }
    }

    @Override // defpackage.o66
    public final void r3(List list) {
        T6(list);
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment, com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final int setContentLayout() {
        return R.layout.dialog_layout_room_contribute_list;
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
}