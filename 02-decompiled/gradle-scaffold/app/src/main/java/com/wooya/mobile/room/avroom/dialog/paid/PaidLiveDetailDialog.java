package com.wooya.mobile.room.avroom.dialog.paid;

import com.wooya.mobile.R;

import android.content.Context;
import android.view.View;
import android.view.Window;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.juxiao.androidx.widget.DrawableTextView;
import com.tongdaxing.erban.libcommon.glide.a;
import com.tongdaxing.xchat_core.ext.WeakReferenceDelegate;
import com.tongdaxing.xchat_core.gift.GiftInfo;
import com.tongdaxing.xchat_core.room.bean.RoomInfo;
import com.tongdaxing.xchat_core.room.bean.RoomTicketInfo;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment;
import com.wooya.mobile.room.avroom.adapter.paid.PaidLiveDetailAdapter;
import com.wooya.mobile.room.avroom.dialog.paid.PaidLiveDetailDialog;
import com.wooya.mobile.room.avroom.dialog.paid.PaidLiveListDetailDialog;
import com.wooya.mobile.room.avroom.fragment.video.VideoRoomMasterDetailsFragment;
import com.wooya.mobile.room.avroom.widget.room.RoomTicketsDetailView;
import com.wooya.mobile.room.layoutmanager.NoBugGridLayoutManager;
import com.wooya.mobile.room.presenter.video.VideoRoomDetailPresenter;
import defpackage.fh5;
import defpackage.h76;
import defpackage.vk9;
import kotlin.Metadata;
import kotlin.jvm.internal.MutablePropertyReference1Impl;

@ev2(VideoRoomDetailPresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Video Live Room — Co-Host / Slave
 * Detected Roles: Video Live Room (Camera / Stream), Room Slave / Co-Host / Audience Perspective, VIP / Noble / CP Couple / Paid Access
 * Domain Role Signals: PaidLiveDetailAdapter, PaidLiveDetailDialog, PaidLiveListDetailDialog, PaidLiveDetailDialogDelegate, paidLiveDetailDialog
 */
public final class PaidLiveDetailDialog extends BaseMvpListStatusDialogFragment<PaidLiveDetailAdapter, h76, VideoRoomDetailPresenter> implements h76 {
    public AppCompatImageView f;
    public AppCompatTextView g;
    public DrawableTextView h;
    public final WeakReferenceDelegate i = new WeakReferenceDelegate();
    public ImageView j;
    public AppCompatTextView k;
    public AppCompatTextView l;
    public static final /* synthetic */ kx6[] n = {new MutablePropertyReference1Impl(PaidLiveDetailDialog.class, "_delegate", "get_delegate()Lcom/wooya/mobile/room/avroom/dialog/paid/PaidLiveDetailDialogDelegate;", 0)};
    public static final alb m = new alb(28);

    @Override // com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public final boolean U6() {
        return false;
    }

    @Override // defpackage.h76
    public final void V0(RoomTicketInfo roomTicketInfo) {
        if (roomTicketInfo != null) {
            GiftInfo gift = roomTicketInfo.getGift();
            if (gift != null) {
                a.o(this.j, gift.getGiftUrl());
                AppCompatTextView appCompatTextView = this.k;
                if (appCompatTextView != null) {
                    appCompatTextView.setText(String.valueOf(gift.getGoldPrice()));
                }
            }
            vk9 vk9Var = (vk9) this.i.getValue(this, n[0]);
            if (vk9Var != null) {
                int totalCount = roomTicketInfo.getTotalCount();
                VideoRoomMasterDetailsFragment videoRoomMasterDetailsFragment = (VideoRoomMasterDetailsFragment) vk9Var;
                y9e y9eVar = videoRoomMasterDetailsFragment.i;
                y9eVar.getClass();
                RoomTicketsDetailView roomTicketsDetailView = ((fh5) y9eVar).D;
                RoomInfo roomInfoI = videoRoomMasterDetailsFragment.getMvpPresenter().i();
                roomTicketsDetailView.I(totalCount, roomInfoI != null ? roomInfoI.isOpenFeeRoom() : false);
            }
            AppCompatTextView appCompatTextView2 = this.l;
            if (appCompatTextView2 != null) {
                appCompatTextView2.setText(getString(R.string.room_tickets_total, new Object[]{Integer.valueOf(roomTicketInfo.getTotalCount())}));
            }
        }
        S6(UiStateKt.toastDefault, R.mipmap.icon_yu_chat_list_empty, roomTicketInfo != null ? roomTicketInfo.getRecords() : null);
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public final BaseQuickAdapter W6() {
        return new PaidLiveDetailAdapter();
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
            mvpPresenter2.R(roomInfoI);
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public final RecyclerView.LayoutManager Y6() {
        Context contextRequireContext = requireContext();
        contextRequireContext.getClass();
        return new NoBugGridLayoutManager(contextRequireContext, 3);
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public final void Z6() {
        AppCompatImageView appCompatImageView = this.f;
        if (appCompatImageView != null) {
            appCompatImageView.setOnClickListener(new View.OnClickListener() { // from class: sk9
                public final void onClick(View view) {
                    alb albVar = PaidLiveDetailDialog.m;
                    this.a.dismiss();
                }
            });
        }
        AppCompatTextView appCompatTextView = this.g;
        if (appCompatTextView != null) {
            appCompatTextView.setOnClickListener(new View.OnClickListener() { // from class: tk9
                public final void onClick(View view) {
                    alb albVar = PaidLiveDetailDialog.m;
                    PaidLiveDetailDialog paidLiveDetailDialog = this.a;
                    vk9 vk9Var = (vk9) paidLiveDetailDialog.i.getValue(paidLiveDetailDialog, PaidLiveDetailDialog.n[0]);
                    if (vk9Var != null) {
                        ((VideoRoomMasterDetailsFragment) vk9Var).showDialogFragment(new PaidLiveListDetailDialog());
                    }
                }
            });
        }
        DrawableTextView drawableTextView = this.h;
        if (drawableTextView != null) {
            drawableTextView.setOnClickListener(new View.OnClickListener() { // from class: uk9
                public final void onClick(View view) {
                    GiftInfo enterRoomGift;
                    jm3 dialogManager;
                    alb albVar = PaidLiveDetailDialog.m;
                    PaidLiveDetailDialog paidLiveDetailDialog = this.a;
                    vk9 vk9Var = (vk9) paidLiveDetailDialog.i.getValue(paidLiveDetailDialog, PaidLiveDetailDialog.n[0]);
                    if (vk9Var != null) {
                        VideoRoomMasterDetailsFragment videoRoomMasterDetailsFragment = (VideoRoomMasterDetailsFragment) vk9Var;
                        RoomInfo roomInfoI = videoRoomMasterDetailsFragment.getMvpPresenter().i();
                        if (roomInfoI != null && (enterRoomGift = roomInfoI.getEnterRoomGift()) != null && roomInfoI.isOpenFeeRoom() && (dialogManager = videoRoomMasterDetailsFragment.getDialogManager()) != null) {
                            dialogManager.m(videoRoomMasterDetailsFragment.getString(R.string.please_confirm_stop_fee_room), true, new rx0(videoRoomMasterDetailsFragment, 22, enterRoomGift, roomInfoI));
                        }
                    }
                    paidLiveDetailDialog.dismiss();
                }
            });
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public final void a7(View view) {
        this.f = view.findViewById(R.id.iv_close);
        this.g = view.findViewById(R.id.tv_view_all);
        this.h = view.findViewById(R.id.dt_confirm);
        this.j = view.findViewById(R.id.iv_gift);
        view.findViewById(R.id.tv_gift_count);
        this.k = view.findViewById(R.id.tv_gift_gold);
        this.l = view.findViewById(R.id.tv_people_total);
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
            mvpPresenter2.R(roomInfoI);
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
            mvpPresenter2.R(roomInfoI);
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment, com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final int setContentLayout() {
        return R.layout.dialog_layout_paid_live_detail;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final boolean setOnTouchOutSideCancel() {
        return false;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final void setWindowLayout(Window window) {
        if (window != null) {
            window.setLayout(-2, -2);
        }
    }
}