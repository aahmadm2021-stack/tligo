package com.wooya.mobile.room.avroom.fragment.pk;

import com.wooya.mobile.R;

import android.os.Bundle;
import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.tongdaxing.xchat_core.ext.WeakReferenceDelegate;
import com.tongdaxing.xchat_core.home.HomeRoom;
import com.wooya.mobile.base.fragment.BaseMvpListFragment;
import com.wooya.mobile.room.avroom.adapter.pk.PkItemInfoAdapter;
import com.wooya.mobile.room.presenter.video.PkViewPresenter;
import defpackage.o66;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.MutablePropertyReference1Impl;

@ev2(PkViewPresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: PK Leader vs Competitor
 * Detected Roles: PK Team Leader vs Challenger
 * Domain Role Signals: PkPreparedStartFriendItemFragment
 */
public final class PkPreparedStartFriendItemFragment extends BaseMvpListFragment<PkItemInfoAdapter, o66, PkViewPresenter> implements o66, BaseQuickAdapter.OnItemChildClickListener {
    public boolean f;
    public final WeakReferenceDelegate g = new WeakReferenceDelegate();
    public static final /* synthetic */ kx6[] i = {new MutablePropertyReference1Impl(PkPreparedStartFriendItemFragment.class, "_innerDelegate", "get_innerDelegate()Lcom/wooya/mobile/room/avroom/widget/pk/OnPreparedPkStartDelegate;", 0)};
    public static final mu9 h = new mu9(0);

    @Override // defpackage.o66
    public final void L(List list) {
        T6(list);
    }

    public final BaseQuickAdapter W6() {
        return new PkItemInfoAdapter(0);
    }

    public final void X6() {
        ((BaseMvpListFragment) this).c.setOnItemChildClickListener(this);
    }

    public final void c7() {
        getMvpPresenter().c(((BaseMvpListFragment) this).e, this.f);
    }

    public final void d7() {
        getMvpPresenter().c(((BaseMvpListFragment) this).e, this.f);
    }

    public final void onInitArguments(Bundle bundle) {
        this.f = bundle != null ? bundle.getBoolean("FRIEND_TYPE", false) : false;
    }

    public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
        HomeRoom homeRoom;
        jm3 dialogManager;
        if (b7()) {
            return;
        }
        List data = ((BaseMvpListFragment) this).c.getData();
        data.getClass();
        if (data.isEmpty() || i2 < 0 || i2 >= data.size() || view == null || view.getId() != R.id.tv_invite_pk) {
            data = null;
        }
        if (data == null || (homeRoom = (HomeRoom) data.get(i2)) == null || (dialogManager = getDialogManager()) == null) {
            return;
        }
        dialogManager.m(getString(R.string.pk_prepared_start_invite_tips, new Object[]{homeRoom.getNick()}), false, new sq8(5, this, homeRoom));
    }

    public final void onLazyLoadData() {
        getMvpPresenter().c(((BaseMvpListFragment) this).e, this.f);
    }
}