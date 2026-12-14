package com.wooya.mobile.room.avroom.dialog.apply;

import com.wooya.mobile.R;

import android.view.View;
import android.view.Window;
import androidx.constraintlayout.widget.Group;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.juxiao.androidx.widget.DrawableTextView;
import com.tongdaxing.xchat_core.ext.WeakReferenceDelegate;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.room.bean.MicroApplyInfo;
import com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment;
import com.wooya.mobile.room.avroom.adapter.multi.MultiMicroApplyAdapter;
import com.wooya.mobile.room.avroom.fragment.video.VideoRoomSlaveMultiDetailsFragment;
import com.wooya.mobile.room.presenter.video.VideoRoomDetailPresenter;
import defpackage.h76;
import defpackage.js8;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.MutablePropertyReference1Impl;

@ev2(VideoRoomDetailPresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats), Host / Room Owner vs Audience
 * Domain Role Signals: MultiMicroApplyAdapter, MultiMicroApplyListDialog, MultiMicroApplyListDialogDelegate
 */
public final class MultiMicroApplyListDialog extends BaseMvpListStatusDialogFragment<MultiMicroApplyAdapter, h76, VideoRoomDetailPresenter> implements h76 {
    public DrawableTextView f;
    public DrawableTextView g;
    public Group h;
    public final WeakReferenceDelegate i = new WeakReferenceDelegate();
    public static final /* synthetic */ kx6[] k = {new MutablePropertyReference1Impl(MultiMicroApplyListDialog.class, "_delegate", "get_delegate()Lcom/wooya/mobile/room/avroom/dialog/apply/MultiMicroApplyListDialogDelegate;", 0)};
    public static final qy8 j = new qy8(26);

    @Override // defpackage.h76
    public final void H6(List list) {
        S6(getString(R.string.no_people_apply_connect), R.mipmap.ic_multi_video_no_people_apply, list);
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public final BaseQuickAdapter W6() {
        return new MultiMicroApplyAdapter(1);
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public final void X6() {
        VideoRoomDetailPresenter mvpPresenter = getMvpPresenter();
        if (mvpPresenter != null) {
            mvpPresenter.O(this.e);
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public final void Z6() {
        DrawableTextView drawableTextView = this.f;
        if (drawableTextView != null) {
            drawableTextView.setOnClickListener(new js8(this, 0));
        }
        DrawableTextView drawableTextView2 = this.g;
        if (drawableTextView2 != null) {
            drawableTextView2.setOnClickListener(new js8(this, 1));
        }
        ((MultiMicroApplyAdapter) this.c).setOnItemChildClickListener(this);
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public final void a7(View view) {
        this.f = view.findViewById(R.id.tv_video_living);
        this.g = view.findViewById(R.id.tv_voice_living);
        Group groupFindViewById = view.findViewById(R.id.group_apply);
        this.h = groupFindViewById;
        if (groupFindViewById != null) {
            groupFindViewById.setVisibility(AvRoomDataManager.get().isApplyMicroInMultiVideoRoom() ? 8 : 0);
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public final void c7() {
        VideoRoomDetailPresenter mvpPresenter = getMvpPresenter();
        if (mvpPresenter != null) {
            mvpPresenter.O(this.e);
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public final void d7() {
        VideoRoomDetailPresenter mvpPresenter = getMvpPresenter();
        if (mvpPresenter != null) {
            mvpPresenter.O(this.e);
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final void dismiss() {
        super.dismiss();
        VideoRoomSlaveMultiDetailsFragment videoRoomSlaveMultiDetailsFragment = (VideoRoomSlaveMultiDetailsFragment) this.i.getValue(this, k[0]);
        if (videoRoomSlaveMultiDetailsFragment != null) {
            videoRoomSlaveMultiDetailsFragment.k9();
        }
    }

    @Override // defpackage.h76
    public final void h6() {
        boolean zIsApplyMicroInMultiVideoRoom = AvRoomDataManager.get().isApplyMicroInMultiVideoRoom();
        Group group = this.h;
        if (group != null) {
            group.setVisibility(zIsApplyMicroInMultiVideoRoom ? 8 : 0);
        }
        this.e = 1;
        VideoRoomDetailPresenter mvpPresenter = getMvpPresenter();
        if (mvpPresenter != null) {
            mvpPresenter.O(this.e);
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        VideoRoomDetailPresenter mvpPresenter;
        if (b7() || view == null || view.getId() != R.id.tv_cancel) {
            return;
        }
        List data = ((MultiMicroApplyAdapter) this.c).getData();
        data.getClass();
        if (data.isEmpty() || i < 0 || i >= data.size()) {
            data = null;
        }
        if (data == null || ((MicroApplyInfo) data.get(i)) == null || (mvpPresenter = getMvpPresenter()) == null) {
            return;
        }
        mvpPresenter.a0(i);
    }

    @Override // defpackage.h76
    public final void p6(int i) {
        ((MultiMicroApplyAdapter) this.c).remove(i);
        List data = ((MultiMicroApplyAdapter) this.c).getData();
        if (!data.isEmpty()) {
            data = null;
        }
        if (data != null) {
            showNoData(R.mipmap.ic_multi_video_no_people_apply, getString(R.string.no_people_apply_connect));
        }
        Group group = this.h;
        if (group != null) {
            group.setVisibility(0);
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment, com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final int setContentLayout() {
        return R.layout.dialog_layout_multi_micro_apply_list;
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
            window.setLayout(-1, -2);
        }
    }
}