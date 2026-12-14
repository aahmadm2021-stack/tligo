package com.wooya.mobile.room.avroom.dialog.paid;

import com.wooya.mobile.R;

import android.os.Bundle;
import android.view.View;
import android.view.Window;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import com.juxiao.androidx.widget.DrawableTextView;
import com.tongdaxing.erban.libcommon.glide.a;
import com.tongdaxing.erban.libcommon.widget.image.RecycledImageView;
import com.tongdaxing.xchat_core.ext.WeakReferenceDelegate;
import com.tongdaxing.xchat_core.room.bean.RoomInfo;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.tongdaxing.xchat_core.statistic.FirebaseEventId;
import com.tongdaxing.xchat_core.utils.FirebaseStatisticManager;
import com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment;
import com.wooya.mobile.room.avroom.dialog.paid.PaidOpenCheckDialog;
import com.wooya.mobile.room.avroom.fragment.video.VideoRoomMasterDetailsFragment;
import com.wooya.mobile.room.presenter.video.VideoRoomDetailPresenter;
import defpackage.h76;
import kotlin.Metadata;
import kotlin.jvm.internal.MutablePropertyReference1Impl;

public final class PaidOpenCheckDialog extends BaseMvpStatusDialogFragment<h76, VideoRoomDetailPresenter> implements h76 {
    public AppCompatImageView b;
    public RecycledImageView c;
    public AppCompatTextView d;
    public DrawableTextView e;
    public DrawableTextView f;
    public int h;
    public int j;
    public static final /* synthetic */ kx6[] l = {new MutablePropertyReference1Impl(PaidOpenCheckDialog.class, "_delegate", "get_delegate()Lcom/wooya/mobile/room/avroom/dialog/paid/PaidOpenCheckDialogDelegate;", 0)};
    public static final i08 k = new i08(28);
    public final String a = "PaidOpenCheckDialog";
    public final WeakReferenceDelegate g = new WeakReferenceDelegate();
    public String i = UiStateKt.toastDefault;

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final void initArguments(Bundle bundle) {
        bundle.getClass();
        this.h = bundle.getInt("GIFT_ID", 0);
        String string = bundle.getString("GIFT_URL", UiStateKt.toastDefault);
        string.getClass();
        this.i = string;
        this.j = bundle.getInt("GIFT_PRICE", 0);
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final void initView(View view, Bundle bundle) {
        view.getClass();
        this.b = view.findViewById(R.id.iv_close);
        this.f = view.findViewById(R.id.dt_cancel);
        this.c = view.findViewById(R.id.iv_gift);
        this.d = view.findViewById(R.id.tv_gift_gold);
        this.e = view.findViewById(R.id.dt_confirm);
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final void onLoadData() {
        a.o(this.c, this.i);
        AppCompatTextView appCompatTextView = this.d;
        if (appCompatTextView != null) {
            appCompatTextView.setText(String.valueOf(this.j));
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        String str = this.a;
        wt6.Y("PaidOpenCheckDialog", str, new long[]{701});
        wt6.Y(str, "checkFeeRoomStatus --> SendFeeRoomGiftDialog : onViewCreated", new long[]{701});
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final int setContentLayout() {
        return R.layout.dialog_layout_paid_live_check;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final void setOnClickListener() {
        AppCompatImageView appCompatImageView = this.b;
        if (appCompatImageView != null) {
            appCompatImageView.setOnClickListener(new View.OnClickListener() { // from class: al9
                public final void onClick(View view) {
                    i08 i08Var = PaidOpenCheckDialog.k;
                    FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Send_Gift_Popup_Click_Refuse_1780);
                    this.a.dismiss();
                }
            });
        }
        DrawableTextView drawableTextView = this.f;
        if (drawableTextView != null) {
            drawableTextView.setOnClickListener(new View.OnClickListener() { // from class: bl9
                public final void onClick(View view) {
                    i08 i08Var = PaidOpenCheckDialog.k;
                    FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Send_Gift_Popup_Click_Refuse_1780);
                    this.a.dismiss();
                }
            });
        }
        DrawableTextView drawableTextView2 = this.e;
        if (drawableTextView2 != null) {
            drawableTextView2.setOnClickListener(new View.OnClickListener() { // from class: cl9
                public final void onClick(View view) {
                    i08 i08Var = PaidOpenCheckDialog.k;
                    FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Send_Gift_Popup_Click_Send_1780);
                    PaidOpenCheckDialog paidOpenCheckDialog = this.a;
                    dl9 dl9Var = (dl9) paidOpenCheckDialog.g.getValue(paidOpenCheckDialog, PaidOpenCheckDialog.l[0]);
                    if (dl9Var != null) {
                        int i = paidOpenCheckDialog.h;
                        VideoRoomMasterDetailsFragment videoRoomMasterDetailsFragment = (VideoRoomMasterDetailsFragment) dl9Var;
                        RoomInfo roomInfoI = videoRoomMasterDetailsFragment.getMvpPresenter().i();
                        if (roomInfoI != null) {
                            jm3 dialogManager = videoRoomMasterDetailsFragment.getDialogManager();
                            if (dialogManager != null) {
                                dialogManager.p();
                            }
                            videoRoomMasterDetailsFragment.getMvpPresenter().H(true, i, roomInfoI);
                        }
                    }
                    paidOpenCheckDialog.dismiss();
                }
            });
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final void setWindowLayout(Window window) {
        if (window != null) {
            window.setLayout(-2, -2);
        }
    }
}