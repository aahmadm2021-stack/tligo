package com.wooya.mobile.room.avroom.dialog.paid;

import com.wooya.mobile.R;

import android.content.Context;
import android.view.View;
import android.view.Window;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.tongdaxing.xchat_core.room.bean.RecordInfo;
import com.tongdaxing.xchat_core.room.bean.RoomInfo;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment;
import com.wooya.mobile.room.avroom.adapter.paid.PaidLiveListDetailAdapter;
import com.wooya.mobile.room.layoutmanager.NoBugLinearLayoutManager;
import com.wooya.mobile.room.presenter.video.VideoRoomDetailPresenter;
import defpackage.h76;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;

@ev2(VideoRoomDetailPresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Host vs Audience
 * Detected Roles: Other User / Visitor View, Video Live Room (Camera / Stream), Host / Room Owner vs Audience, VIP / Noble / CP Couple / Paid Access
 * Other-User / Visitor Signals: isFollow
 * Domain Role Signals: PaidLiveListDetailAdapter, PaidLiveListDetailDialog, paidLiveListDetailAdapter
 */
public final class PaidLiveListDetailDialog extends BaseMvpListStatusDialogFragment<PaidLiveListDetailAdapter, h76, VideoRoomDetailPresenter> implements h76 {
    public ImageView f;

    @Override // defpackage.h76
    public final void E4(long j) {
        PaidLiveListDetailAdapter paidLiveListDetailAdapter = (PaidLiveListDetailAdapter) this.c;
        List data = paidLiveListDetailAdapter.getData();
        data.getClass();
        ArrayList arrayList = new ArrayList(z42.o(data, 10));
        int i = 0;
        for (Object obj : data) {
            int i2 = i + 1;
            if (i < 0) {
                y42.n();
                throw null;
            }
            RecordInfo recordInfo = (RecordInfo) obj;
            if (recordInfo.getUid() == j) {
                recordInfo.setFollow(false);
                paidLiveListDetailAdapter.notifyItemChanged(i);
            }
            arrayList.add(Unit.a);
            i = i2;
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public final BaseQuickAdapter W6() {
        return new PaidLiveListDetailAdapter();
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public final void X6() {
        VideoRoomDetailPresenter mvpPresenter = getMvpPresenter();
        RoomInfo roomInfoI = mvpPresenter != null ? mvpPresenter.i() : null;
        if (roomInfoI == null) {
            T6(null);
            return;
        }
        VideoRoomDetailPresenter mvpPresenter2 = getMvpPresenter();
        if (mvpPresenter2 != null) {
            mvpPresenter2.S(roomInfoI, this.e);
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public final RecyclerView.LayoutManager Y6() {
        Context contextRequireContext = requireContext();
        contextRequireContext.getClass();
        return new NoBugLinearLayoutManager(contextRequireContext, 1);
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public final void Z6() {
        ((PaidLiveListDetailAdapter) this.c).setOnItemClickListener(this);
        ((PaidLiveListDetailAdapter) this.c).setOnItemChildClickListener(this);
        ImageView imageView = this.f;
        if (imageView != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: wk9
                public final void onClick(View view) {
                    this.a.dismiss();
                }
            });
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public final void a7(View view) {
        this.f = view.findViewById(R.id.iv_close);
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public final void c7() {
        VideoRoomDetailPresenter mvpPresenter = getMvpPresenter();
        RoomInfo roomInfoI = mvpPresenter != null ? mvpPresenter.i() : null;
        if (roomInfoI == null) {
            T6(null);
            return;
        }
        VideoRoomDetailPresenter mvpPresenter2 = getMvpPresenter();
        if (mvpPresenter2 != null) {
            mvpPresenter2.S(roomInfoI, this.e);
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public final void d7() {
        VideoRoomDetailPresenter mvpPresenter = getMvpPresenter();
        RoomInfo roomInfoI = mvpPresenter != null ? mvpPresenter.i() : null;
        if (roomInfoI == null) {
            T6(null);
            return;
        }
        VideoRoomDetailPresenter mvpPresenter2 = getMvpPresenter();
        if (mvpPresenter2 != null) {
            mvpPresenter2.S(roomInfoI, this.e);
        }
    }

    @Override // defpackage.h76
    public final void e3(List list) {
        S6(UiStateKt.toastDefault, R.mipmap.icon_yu_chat_list_empty, list);
    }

    @Override // defpackage.h76
    public final void m(long j) {
        PaidLiveListDetailAdapter paidLiveListDetailAdapter = (PaidLiveListDetailAdapter) this.c;
        List data = paidLiveListDetailAdapter.getData();
        data.getClass();
        ArrayList arrayList = new ArrayList(z42.o(data, 10));
        int i = 0;
        for (Object obj : data) {
            int i2 = i + 1;
            if (i < 0) {
                y42.n();
                throw null;
            }
            RecordInfo recordInfo = (RecordInfo) obj;
            if (recordInfo.getUid() == j) {
                recordInfo.setFollow(true);
                paidLiveListDetailAdapter.notifyItemChanged(i);
            }
            arrayList.add(Unit.a);
            i = i2;
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment, com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final void onDestroyView() {
        ((PaidLiveListDetailAdapter) this.c).setOnItemClickListener((BaseQuickAdapter.OnItemClickListener) null);
        ((PaidLiveListDetailAdapter) this.c).setOnItemChildClickListener((BaseQuickAdapter.OnItemChildClickListener) null);
        super.onDestroyView();
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        RecordInfo recordInfo;
        view.getClass();
        if (view.getId() == R.id.iv_follow) {
            List data = ((PaidLiveListDetailAdapter) this.c).getData();
            if (i < 0 || i >= data.size()) {
                data = null;
            }
            if (data == null || (recordInfo = (RecordInfo) data.get(i)) == null) {
                return;
            }
            jm3 dialogManager = getDialogManager();
            if (dialogManager != null) {
                dialogManager.p();
            }
            VideoRoomDetailPresenter mvpPresenter = getMvpPresenter();
            if (mvpPresenter != null) {
                mvpPresenter.K(recordInfo.isFollow() ? 2 : 1, recordInfo.getUid());
            }
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        b7();
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment, com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final int setContentLayout() {
        return R.layout.dialog_layout_paid_live_list_detail;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final boolean setOnTouchOutSideCancel() {
        return true;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final int setWindowAnimations() {
        return 0;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final void setWindowLayout(Window window) {
        if (window != null) {
            window.setLayout(-2, -2);
        }
    }
}