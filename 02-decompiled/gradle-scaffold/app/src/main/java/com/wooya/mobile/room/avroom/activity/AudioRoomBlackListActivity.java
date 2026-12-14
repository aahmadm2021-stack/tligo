package com.wooya.mobile.room.avroom.activity;

import com.wooya.mobile.R;

import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.tongdaxing.xchat_core.bean.IMChatRoomMember;
import com.tongdaxing.xchat_core.room.presenter.RoomBlackPresenter;
import com.tongdaxing.xchat_core.room.view.IRoomBlackView;
import com.wooya.mobile.base.activity.BaseMvpListActivity;
import com.wooya.mobile.room.avroom.adapter.audio.AudioRoomBlackAdapter;
import defpackage.ha;
import defpackage.hb;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@ev2(RoomBlackPresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats), Room Moderator / Banned / Blacklisted
 * Domain Role Signals: RoomBlackPresenter
 */
public final class AudioRoomBlackListActivity extends BaseMvpListActivity<AudioRoomBlackAdapter, IRoomBlackView, RoomBlackPresenter> implements IRoomBlackView {
    public static final /* synthetic */ int k = 0;
    public final ta7 i = kotlin.a.b(new ha(this, 9));
    public int j;

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final BaseQuickAdapter B1() {
        return new AudioRoomBlackAdapter();
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void L1() {
        ((AudioRoomBlackAdapter) this.c).setOnItemClickListener(this);
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void S1() {
        getMvpPresenter().queryNormalListFromIm(((Number) this.i.getValue()).longValue(), this.j);
    }

    @Override // com.tongdaxing.xchat_core.room.view.IRoomBlackView
    public final void makeBlackListSuccess(String str, boolean z) {
        if (str == null || str.length() == 0) {
            return;
        }
        List data = ((AudioRoomBlackAdapter) this.c).getData();
        data.getClass();
        if (data.isEmpty()) {
            data = null;
        }
        if (data != null) {
            hideStatus();
            ListIterator listIterator = data.listIterator();
            while (listIterator.hasNext()) {
                if (Intrinsics.b(((IMChatRoomMember) listIterator.next()).getAccount(), str)) {
                    listIterator.remove();
                }
            }
            ((AudioRoomBlackAdapter) this.c).notifyDataSetChanged();
            if (data.isEmpty()) {
                showNoData(getString(R.string.black_list_not_set));
            }
        } else {
            showNoData(getString(R.string.black_list_not_set));
        }
        toast(getString(R.string.black_operate_success));
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        IMChatRoomMember iMChatRoomMember;
        List data = ((AudioRoomBlackAdapter) this.c).getData();
        data.getClass();
        if (data.isEmpty() || i < 0 || i >= data.size()) {
            data = null;
        }
        if (data == null || (iMChatRoomMember = (IMChatRoomMember) data.get(i)) == null) {
            return;
        }
        getDialogManager().m(ric.D(getString(R.string.black_will), iMChatRoomMember.getNick(), getString(R.string.black_list_remove_tip)), true, new hb(1, this, iMChatRoomMember));
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void onReloadData() {
        getMvpPresenter().queryNormalListFromIm(((Number) this.i.getValue()).longValue(), this.j);
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void p2(boolean z) {
        BaseQuickAdapter baseQuickAdapter;
        int size = 0;
        if (!z && (baseQuickAdapter = this.c) != null && !sxe.E(((AudioRoomBlackAdapter) baseQuickAdapter).getData())) {
            size = ((AudioRoomBlackAdapter) this.c).getData().size() + 1;
        }
        this.j = size;
        getMvpPresenter().queryNormalListFromIm(((Number) this.i.getValue()).longValue(), this.j);
    }

    @Override // com.tongdaxing.xchat_core.room.view.IRoomBlackView
    public final void queryNormalListResult(List list) {
        b1(getString(R.string.black_list_not_set), R.mipmap.icon_black_list_empty, list);
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final String r2() {
        String string = getString(R.string.black_list);
        string.getClass();
        return string;
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}