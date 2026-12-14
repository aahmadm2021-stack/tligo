package com.wooya.mobile.room.avroom.dialog.naming;

import com.wooya.mobile.R;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.tongdaxing.xchat_core.ext.WeakReferenceDelegate;
import com.tongdaxing.xchat_core.user.bean.naming.GiftWallInfo;
import com.tongdaxing.xchat_core.user.bean.naming.NamingGiftUIModel;
import com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment;
import com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment;
import com.wooya.mobile.room.presenter.naming.NamingGiftPresenter;
import com.wooya.mobile.ui.me.user.adapter.GiftWallAdapter;
import defpackage.ay8;
import defpackage.by8;
import defpackage.cy8;
import defpackage.i66;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.MutablePropertyReference1Impl;

@ev2(NamingGiftPresenter.class)
public final class NamingGiftWallDialog extends BaseMvpListStatusDialogFragment<GiftWallAdapter, i66, NamingGiftPresenter> implements i66 {
    public long f;
    public boolean g;
    public final WeakReferenceDelegate h = new WeakReferenceDelegate();
    public static final /* synthetic */ kx6[] j = {new MutablePropertyReference1Impl(NamingGiftWallDialog.class, "_delegate", "get_delegate()Lcom/wooya/mobile/room/avroom/dialog/naming/NamingGiftWallDialogDelegate;", 0)};
    public static final dj6 i = new dj6(27);

    @Override // com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public final BaseQuickAdapter W6() {
        return new GiftWallAdapter(false);
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public final void X6() {
        NamingGiftPresenter mvpPresenter = getMvpPresenter();
        if (mvpPresenter != null) {
            mvpPresenter.b(this.f, this.g);
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public final RecyclerView.LayoutManager Y6() {
        return new GridLayoutManager(requireContext(), 4);
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public final void Z6() {
        ((GiftWallAdapter) this.c).setOnItemClickListener(this);
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public final void a7(View view) {
        Resources resources;
        Resources resources2;
        CommonViewExtKt.setThrottleClickListener(view.findViewById(R.id.naming_gift_wall_exit), new ay8(this, 0));
        CommonViewExtKt.setThrottleClickListener(view.findViewById(R.id.naming_gift_wall_rule), new ay8(this, 1));
        Context context = getContext();
        float dimension = 0.0f;
        float dimension2 = (context == null || (resources2 = context.getResources()) == null) ? 0.0f : resources2.getDimension(R.dimen.dp_10);
        Context context2 = getContext();
        if (context2 != null && (resources = context2.getResources()) != null) {
            dimension = resources.getDimension(R.dimen.dp_4);
        }
        this.b.addItemDecoration(new by8(dimension, dimension2));
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public final void c7() {
        NamingGiftPresenter mvpPresenter = getMvpPresenter();
        if (mvpPresenter != null) {
            mvpPresenter.b(this.f, this.g);
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public final void d7() {
        NamingGiftPresenter mvpPresenter = getMvpPresenter();
        if (mvpPresenter != null) {
            mvpPresenter.b(this.f, this.g);
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final void initArguments(Bundle bundle) {
        bundle.getClass();
        this.f = bundle.getLong("UID", 0L);
        this.g = bundle.getBoolean("isMySelf", false);
    }

    @Override // defpackage.i66
    public final void l(List list) {
        T6(list);
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
        GiftWallInfo giftWallInfo;
        List data = ((GiftWallAdapter) this.c).getData();
        data.getClass();
        if (data.isEmpty() || i2 < 0 || i2 >= data.size()) {
            data = null;
        }
        if (data == null || (giftWallInfo = (GiftWallInfo) data.get(i2)) == null) {
            return;
        }
        cy8 cy8Var = (cy8) this.h.getValue(this, j[0]);
        if (cy8Var != null) {
            BaseRoomDetailsFragment baseRoomDetailsFragment = (BaseRoomDetailsFragment) cy8Var;
            NamingGiftWallUserRankDialog.j.getClass();
            Bundle bundle = new Bundle();
            bundle.putParcelable("GIFT_UI_MODEL", NamingGiftUIModel.Companion.init(giftWallInfo));
            NamingGiftWallUserRankDialog namingGiftWallUserRankDialog = new NamingGiftWallUserRankDialog();
            namingGiftWallUserRankDialog.setArguments(bundle);
            namingGiftWallUserRankDialog.g.setValue(namingGiftWallUserRankDialog, NamingGiftWallUserRankDialog.k[0], baseRoomDetailsFragment);
            baseRoomDetailsFragment.showDialogFragment(namingGiftWallUserRankDialog);
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment, com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final int setContentLayout() {
        return R.layout.dialog_layout_naming_gift_wall;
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