package com.wooya.mobile.room.dialog.packet;

import com.wooya.mobile.R;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import com.tongdaxing.erban.libcommon.glide.a;
import com.tongdaxing.xchat_core.room.bean.lucky.LuckyBagInfo;
import com.wooya.mobile.base.fragment.BaseCustomDialogFragment;
import com.wooya.mobile.room.avroom.activity.redpackage.RoomLuckyBagRecordActivity;
import com.wooya.mobile.room.dialog.packet.LuckyBagReceiveDetailDialog;
import kotlin.Metadata;

public final class LuckyBagReceiveDetailDialog extends BaseCustomDialogFragment {
    public AppCompatImageView d;
    public AppCompatImageView e;
    public AppCompatTextView f;
    public AppCompatTextView g;
    public AppCompatImageView h;
    public AppCompatTextView i;
    public AppCompatImageView j;
    public AppCompatTextView k;
    public AppCompatImageView l;
    public LuckyBagInfo m;
    public int n;

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final void S6(View view) {
        if (this.m == null) {
            dismiss();
            return;
        }
        this.j = view.findViewById(R.id.ivState);
        this.d = view.findViewById(R.id.iv_avatar);
        this.e = view.findViewById(R.id.iv_receive_bg);
        this.f = view.findViewById(R.id.tv_nick);
        this.g = view.findViewById(R.id.tv_gold);
        this.h = view.findViewById(R.id.iv_gold);
        this.i = view.findViewById(R.id.tv_tips);
        this.k = view.findViewById(R.id.tv_receive_detail);
        this.l = view.findViewById(R.id.iv_close);
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final void U6() {
        AppCompatTextView appCompatTextView = this.k;
        if (appCompatTextView != null) {
            appCompatTextView.setOnClickListener(new View.OnClickListener() { // from class: ax7
                public final void onClick(View view) {
                    LuckyBagReceiveDetailDialog luckyBagReceiveDetailDialog = this.a;
                    LuckyBagInfo luckyBagInfo = luckyBagReceiveDetailDialog.m;
                    if (luckyBagInfo != null) {
                        int i = RoomLuckyBagRecordActivity.n;
                        Context contextRequireContext = luckyBagReceiveDetailDialog.requireContext();
                        contextRequireContext.getClass();
                        pia.U(contextRequireContext, luckyBagInfo);
                    }
                    luckyBagReceiveDetailDialog.dismiss();
                }
            });
        }
        AppCompatImageView appCompatImageView = this.l;
        if (appCompatImageView != null) {
            appCompatImageView.setOnClickListener(new View.OnClickListener() { // from class: bx7
                public final void onClick(View view) {
                    this.a.dismiss();
                }
            });
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final void initArguments(Bundle bundle) {
        if (bundle != null) {
            this.m = (LuckyBagInfo) bundle.getParcelable("LUCKY_BAG_INFO");
            this.n = bundle.getInt("LUCKY_BAG_RECEIVE_GOLD", 0);
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final void initiate() {
        AppCompatImageView appCompatImageView;
        LuckyBagInfo luckyBagInfo = this.m;
        if (luckyBagInfo != null) {
            AppCompatTextView appCompatTextView = this.g;
            if (appCompatTextView != null) {
                appCompatTextView.setText(String.valueOf(this.n));
            }
            a.g(this.d, luckyBagInfo.getAvatar(), true, 0, 4);
            AppCompatTextView appCompatTextView2 = this.f;
            if (appCompatTextView2 != null) {
                appCompatTextView2.setText(getString(R.string.send_lucky_bag, new Object[]{luckyBagInfo.getNick()}));
            }
            AppCompatImageView appCompatImageView2 = this.h;
            if (appCompatImageView2 != null) {
                appCompatImageView2.setVisibility(this.n > 0 ? 0 : 4);
            }
            AppCompatTextView appCompatTextView3 = this.g;
            if (appCompatTextView3 != null) {
                appCompatTextView3.setVisibility(this.n <= 0 ? 4 : 0);
            }
            AppCompatTextView appCompatTextView4 = this.i;
            if (appCompatTextView4 != null) {
                appCompatTextView4.setText(getString(this.n > 0 ? R.string.grab_lucky_bag_tips_success : R.string.grab_lucky_bag_tips_fail));
            }
            AppCompatImageView appCompatImageView3 = this.j;
            if (appCompatImageView3 != null) {
                appCompatImageView3.setImageResource(this.n > 0 ? R.mipmap.ic_room_lucky_bag_receive_get : R.mipmap.ic_room_lucky_bag_receive_none);
            }
            if (this.n != 0 || (appCompatImageView = this.e) == null) {
                return;
            }
            appCompatImageView.setImageResource(R.mipmap.ic_room_lucky_bag_receive_bg3);
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final int setContentLayout() {
        return R.layout.dialog_lucky_bag_receive_detail;
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final void setWindowLayout(Window window) {
        window.setLayout(-1, n10.N(this.c));
    }
}