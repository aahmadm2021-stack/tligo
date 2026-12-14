package com.wooya.mobile.room.dialog.pk;

import com.wooya.mobile.R;

import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.appcompat.widget.AppCompatTextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.juxiao.androidx.widget.DrawableTextView;
import com.tongdaxing.xchat_core.ext.WeakReferenceDelegate;
import com.tongdaxing.xchat_core.home.HomeRoom;
import com.tongdaxing.xchat_core.room.bean.RoomInfo;
import com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment;
import com.wooya.mobile.room.avroom.adapter.pk.PkItemInfoAdapter;
import com.wooya.mobile.room.presenter.video.PkViewPresenter;
import com.wooya.mobile.ui.me.user.activity.UserInfoActivity;
import defpackage.hd9;
import defpackage.ku9;
import defpackage.o66;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.MutablePropertyReference1Impl;

@ev2(PkViewPresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: PK Leader vs Competitor
 * Detected Roles: PK Team Leader vs Challenger
 * Domain Role Signals: PkPreparedStartDialog
 */
public final class PkPreparedStartDialog extends BaseMvpListStatusDialogFragment<PkItemInfoAdapter, o66, PkViewPresenter> implements o66 {
    public AppCompatTextView f;
    public DrawableTextView g;
    public DrawableTextView h;
    public final WeakReferenceDelegate i = new WeakReferenceDelegate();
    public static final /* synthetic */ kx6[] k = {new MutablePropertyReference1Impl(PkPreparedStartDialog.class, "_delegate", "get_delegate()Lcom/wooya/mobile/room/avroom/widget/pk/OnPreparedPkStartDelegate;", 0)};
    public static final qy8 j = new qy8(29);

    @Override // com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public final BaseQuickAdapter W6() {
        return new PkItemInfoAdapter(0);
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public final void X6() {
        PkViewPresenter mvpPresenter = getMvpPresenter();
        if (mvpPresenter != null) {
            mvpPresenter.d(this.e);
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public final void Z6() {
        AppCompatTextView appCompatTextView = this.f;
        if (appCompatTextView != null) {
            appCompatTextView.setOnClickListener(new ku9(this, 0));
        }
        DrawableTextView drawableTextView = this.g;
        if (drawableTextView != null) {
            drawableTextView.setOnClickListener(new ku9(this, 1));
        }
        DrawableTextView drawableTextView2 = this.h;
        if (drawableTextView2 != null) {
            drawableTextView2.setOnClickListener(new ku9(this, 2));
        }
        this.c.setOnItemClickListener(this);
        this.c.setOnItemChildClickListener(this);
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public final void a7(View view) {
        this.f = view.findViewById(R.id.tv_rule);
        this.g = view.findViewById(R.id.tv_pk_random);
        this.h = view.findViewById(R.id.tv_pk_friends);
    }

    @Override // defpackage.o66
    public final void c3(ArrayList arrayList) {
        T6(arrayList);
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public final void c7() {
        PkViewPresenter mvpPresenter = getMvpPresenter();
        if (mvpPresenter != null) {
            mvpPresenter.d(this.e);
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public final void d7() {
        PkViewPresenter mvpPresenter = getMvpPresenter();
        if (mvpPresenter != null) {
            mvpPresenter.d(this.e);
        }
    }

    public final hd9 e7() {
        return (hd9) this.i.getValue(this, k[0]);
    }

    public final void onDismiss(DialogInterface dialogInterface) {
        dialogInterface.getClass();
        hd9 hd9VarE7 = e7();
        if (hd9VarE7 != null) {
            hd9VarE7.m4();
        }
        this.i.setValue(this, k[0], (Object) null);
        super/*androidx.fragment.app.DialogFragment*/.onDismiss(dialogInterface);
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        HomeRoom homeRoom;
        jm3 dialogManager;
        if (b7()) {
            return;
        }
        List data = this.c.getData();
        data.getClass();
        if (data.isEmpty() || i < 0 || i >= data.size()) {
            data = null;
        }
        if (data == null || (homeRoom = (HomeRoom) data.get(i)) == null) {
            return;
        }
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.tv_search) {
            hd9 hd9VarE7 = e7();
            if (hd9VarE7 != null) {
                hd9VarE7.L0();
            }
            dismiss();
            return;
        }
        if (numValueOf == null || numValueOf.intValue() != R.id.tv_invite_pk || (dialogManager = getDialogManager()) == null) {
            return;
        }
        dialogManager.m(getString(R.string.pk_prepared_start_invite_tips, new Object[]{homeRoom.getNick()}), true, new sq8(4, this, homeRoom));
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        RoomInfo roomInfo;
        if (b7()) {
            return;
        }
        List data = this.c.getData();
        data.getClass();
        if (data.isEmpty() || i < 0 || i >= data.size()) {
            data = null;
        }
        if (data == null || (roomInfo = (HomeRoom) data.get(i)) == null) {
            return;
        }
        RoomInfo roomInfo2 = ((HomeRoom) roomInfo).itemType != 1 ? roomInfo : null;
        if (roomInfo2 != null) {
            int i2 = UserInfoActivity.x;
            Context contextRequireContext = requireContext();
            contextRequireContext.getClass();
            rv1.K(contextRequireContext, roomInfo2.getUid());
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment, com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final int setContentLayout() {
        return R.layout.dialog_layout_pk_prepared_start;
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