package com.wooya.mobile.ui.vip.dialog;

import com.wooya.mobile.R;

import android.os.Bundle;
import android.view.View;
import android.view.Window;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.tongdaxing.xchat_core.user.bean.vip.VipSendRecordListBean;
import com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment;
import com.wooya.mobile.ui.vip.adapter.SendVipRecordAdapter;
import com.wooya.mobile.ui.vip.presenter.SendVipPresenter;
import defpackage.z66;
import kotlin.Metadata;

@ev2(SendVipPresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: VIP / CP / Paid Tier
 * Detected Roles: VIP / Noble / CP Couple / Paid Access
 * Domain Role Signals: SendVipRecordAdapter, SendVipPresenter, SendVipRecordDialog
 */
public final class SendVipRecordDialog extends BaseMvpListStatusDialogFragment<SendVipRecordAdapter, z66, SendVipPresenter> implements z66 {
    @Override // defpackage.z66
    public final void R2(VipSendRecordListBean vipSendRecordListBean) {
        T6(vipSendRecordListBean != null ? vipSendRecordListBean.getList() : null);
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public final BaseQuickAdapter W6() {
        return new SendVipRecordAdapter();
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public final void X6() {
        SendVipPresenter mvpPresenter = getMvpPresenter();
        if (mvpPresenter != null) {
            mvpPresenter.c(this.e);
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public final void c7() {
        SendVipPresenter mvpPresenter = getMvpPresenter();
        if (mvpPresenter != null) {
            mvpPresenter.c(this.e);
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public final void d7() {
        SendVipPresenter mvpPresenter = getMvpPresenter();
        if (mvpPresenter != null) {
            mvpPresenter.c(this.e);
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        view.findViewById(R.id.ivBack).setOnClickListener(new View.OnClickListener() { // from class: kkb
            public final void onClick(View view2) {
                this.a.dismiss();
            }
        });
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment, com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final int setContentLayout() {
        return R.layout.dialog_send_vip_record;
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
        window.getClass();
        window.setLayout(-1, -2);
    }
}