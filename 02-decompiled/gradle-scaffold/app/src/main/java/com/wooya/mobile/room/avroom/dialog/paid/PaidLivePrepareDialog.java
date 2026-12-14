package com.wooya.mobile.room.avroom.dialog.paid;

import com.wooya.mobile.R;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.juxiao.androidx.widget.DrawableTextView;
import com.tongdaxing.xchat_core.ext.WeakReferenceDelegate;
import com.tongdaxing.xchat_core.gift.GiftInfo;
import com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment;
import com.wooya.mobile.room.avroom.adapter.paid.PaidLivePrepareAdapter;
import com.wooya.mobile.room.avroom.dialog.paid.PaidLivePrepareDialog;
import com.wooya.mobile.room.avroom.dialog.paid.PaidOpenCheckDialog;
import com.wooya.mobile.room.avroom.fragment.video.VideoRoomMasterDetailsFragment;
import com.wooya.mobile.room.layoutmanager.NoBugLinearLayoutManager;
import com.wooya.mobile.room.presenter.video.VideoRoomDetailPresenter;
import defpackage.h76;
import defpackage.k26;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.MutablePropertyReference1Impl;

@ev2(VideoRoomDetailPresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Video Live Room — Host / Master
 * Detected Roles: Video Live Room (Camera / Stream), Room Master / Host Perspective, VIP / Noble / CP Couple / Paid Access
 * Domain Role Signals: PaidLivePrepareAdapter, PaidLivePrepareDialog, PaidLivePrepareDialogDelegate, paidLivePrepareDialog, paidLivePrepareAdapter
 * Key Role Branches:
 *   - L88 [Host / Master / Slave]: if (giftInfo != null && (zk9Var = (zk9) paidLivePrepareDialog.h.getValue(paidLivePrepareDialog, 
 */
public final class PaidLivePrepareDialog extends BaseMvpListStatusDialogFragment<PaidLivePrepareAdapter, h76, VideoRoomDetailPresenter> implements h76 {
    public ImageView f;
    public DrawableTextView g;
    public final WeakReferenceDelegate h = new WeakReferenceDelegate();
    public static final /* synthetic */ kx6[] j = {new MutablePropertyReference1Impl(PaidLivePrepareDialog.class, "_delegate", "get_delegate()Lcom/wooya/mobile/room/avroom/dialog/paid/PaidLivePrepareDialogDelegate;", 0)};
    public static final tyd i = new tyd(28);

    @Override // defpackage.h76
    public final void K4(List list) {
        T6(list);
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public final boolean U6() {
        return false;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public final BaseQuickAdapter W6() {
        return new PaidLivePrepareAdapter();
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public final void X6() {
        VideoRoomDetailPresenter mvpPresenter = getMvpPresenter();
        if (mvpPresenter != null) {
            mvpPresenter.Q();
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public final RecyclerView.LayoutManager Y6() {
        Context contextRequireContext = requireContext();
        contextRequireContext.getClass();
        return new NoBugLinearLayoutManager(contextRequireContext, 0, false);
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public final void Z6() {
        ((PaidLivePrepareAdapter) this.c).setOnItemClickListener(this);
        ImageView imageView = this.f;
        if (imageView != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: xk9
                public final void onClick(View view) {
                    tyd tydVar = PaidLivePrepareDialog.i;
                    this.a.dismiss();
                }
            });
        }
        DrawableTextView drawableTextView = this.g;
        if (drawableTextView != null) {
            drawableTextView.setOnClickListener(new View.OnClickListener() { // from class: yk9
                public final void onClick(View view) {
                    zk9 zk9Var;
                    int i2;
                    tyd tydVar = PaidLivePrepareDialog.i;
                    PaidLivePrepareDialog paidLivePrepareDialog = this.a;
                    PaidLivePrepareAdapter paidLivePrepareAdapter = (PaidLivePrepareAdapter) paidLivePrepareDialog.c;
                    GiftInfo giftInfo = (sxe.E(paidLivePrepareAdapter.getData()) || (i2 = paidLivePrepareAdapter.a) < 0 || i2 >= paidLivePrepareAdapter.getData().size()) ? null : (GiftInfo) paidLivePrepareAdapter.getData().get(paidLivePrepareAdapter.a);
                    if (giftInfo != null && (zk9Var = (zk9) paidLivePrepareDialog.h.getValue(paidLivePrepareDialog, PaidLivePrepareDialog.j[0])) != null) { // [ROLE: Host / Master / Slave]
                        VideoRoomMasterDetailsFragment videoRoomMasterDetailsFragment = (VideoRoomMasterDetailsFragment) zk9Var;
                        i08 i08Var = PaidOpenCheckDialog.k;
                        int giftId = giftInfo.getGiftId();
                        String giftUrl = giftInfo.getGiftUrl();
                        giftUrl.getClass();
                        int goldPrice = giftInfo.getGoldPrice();
                        i08Var.getClass();
                        PaidOpenCheckDialog paidOpenCheckDialog = new PaidOpenCheckDialog();
                        Bundle bundle = new Bundle();
                        bundle.putInt("GIFT_ID", giftId);
                        bundle.putString("GIFT_URL", giftUrl);
                        bundle.putInt("GIFT_PRICE", goldPrice);
                        paidOpenCheckDialog.setArguments(bundle);
                        paidOpenCheckDialog.g.setValue(paidOpenCheckDialog, PaidOpenCheckDialog.l[0], videoRoomMasterDetailsFragment);
                        videoRoomMasterDetailsFragment.showDialogFragment(paidOpenCheckDialog);
                    }
                    paidLivePrepareDialog.dismiss();
                }
            });
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public final void a7(View view) {
        this.f = view.findViewById(R.id.iv_close);
        this.g = view.findViewById(R.id.dt_confirm);
        RecyclerView recyclerView = this.b;
        Context contextRequireContext = requireContext();
        contextRequireContext.getClass();
        recyclerView.addItemDecoration(new k26(0, contextRequireContext, 6));
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public final void c7() {
        VideoRoomDetailPresenter mvpPresenter = getMvpPresenter();
        if (mvpPresenter != null) {
            mvpPresenter.Q();
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public final void d7() {
        VideoRoomDetailPresenter mvpPresenter = getMvpPresenter();
        if (mvpPresenter != null) {
            mvpPresenter.Q();
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
        if (b7()) {
            return;
        }
        PaidLivePrepareAdapter paidLivePrepareAdapter = (PaidLivePrepareAdapter) this.c;
        paidLivePrepareAdapter.a = i2;
        paidLivePrepareAdapter.notifyItemRangeChanged(0, paidLivePrepareAdapter.getItemCount());
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment, com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final int setContentLayout() {
        return R.layout.dialog_layout_paid_live_prepare;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final boolean setOnTouchOutSideCancel() {
        return true;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final void setWindowLayout(Window window) {
        if (window != null) {
            window.setLayout(-2, -2);
        }
    }
}