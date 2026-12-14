package com.wooya.mobile.room.avroom.activity;

import com.wooya.mobile.R;

import android.content.Intent;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.tongdaxing.xchat_core.bean.IMChatRoomMember;
import com.tongdaxing.xchat_core.room.presenter.RoomManagerPresenter;
import com.tongdaxing.xchat_core.room.view.IRoomManagerView;
import com.wooya.mobile.base.activity.BaseMvpListActivity;
import com.wooya.mobile.room.avroom.adapter.set.RoomManagerListAdapter;
import com.wooya.mobile.ui.me.user.activity.UserInfoActivity;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@ev2(RoomManagerPresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Moderator / Ban / Blacklist Control
 * Detected Roles: Room Moderator / Banned / Blacklisted
 * Domain Role Signals: RoomManagerPresenter, RoomManagerListAdapter, RoomManagerListActivity
 * Key Role Branches:
 *   - L74 [Moderator / Ban]: if (((RoomManagerListAdapter) this.c).getData().isEmpty()) {
 */
public final class RoomManagerListActivity extends BaseMvpListActivity<RoomManagerListAdapter, IRoomManagerView, RoomManagerPresenter> implements IRoomManagerView {
    public static final /* synthetic */ int i = 0;

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final BaseQuickAdapter B1() {
        return new RoomManagerListAdapter();
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final RecyclerView.LayoutManager G1() {
        return new LinearLayoutManager(this);
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void L1() {
        ((RoomManagerListAdapter) this.c).setOnItemClickListener(this);
        ((RoomManagerListAdapter) this.c).setOnItemChildClickListener(this);
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void S1() {
        getMvpPresenter().queryManagerList();
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void m2() {
        getMvpPresenter().queryManagerList();
    }

    @Override // com.tongdaxing.xchat_core.room.view.IRoomMemberView
    public final void markManagerListSuccess(int i2, String str) {
        str.getClass();
        List data = ((RoomManagerListAdapter) this.c).getData();
        data.getClass();
        Iterator it = data.iterator();
        int i3 = 0;
        while (true) {
            if (!it.hasNext()) {
                i3 = -1;
                break;
            } else if (Intrinsics.b(((IMChatRoomMember) it.next()).getAccount(), str)) {
                break;
            } else {
                i3++;
            }
        }
        Number numberValueOf = Integer.valueOf(i3);
        if (i3 < 0) {
            numberValueOf = null;
        }
        if (numberValueOf != null) {
            ((RoomManagerListAdapter) this.c).e(numberValueOf.intValue());
            if (((RoomManagerListAdapter) this.c).getData().isEmpty()) { // [ROLE: Moderator / Ban]
                showNoData(getString(R.string.room_manager_not_set));
            }
        }
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final boolean o1() {
        return false;
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
        IMChatRoomMember iMChatRoomMember;
        List data = ((RoomManagerListAdapter) this.c).getData();
        data.getClass();
        if (data.isEmpty() || i2 < 0 || i2 >= data.size()) {
            data = null;
        }
        if (data == null || (iMChatRoomMember = (IMChatRoomMember) data.get(i2)) == null) {
            return;
        }
        getDialogManager().m(ric.D(getString(R.string.black_will), iMChatRoomMember.getNick(), getString(R.string.remove_manager_list)), true, new g32(this, i2, iMChatRoomMember, 6));
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
        IMChatRoomMember iMChatRoomMember;
        List data = ((RoomManagerListAdapter) this.c).getData();
        data.getClass();
        if (data.isEmpty() || i2 < 0 || i2 >= data.size()) {
            data = null;
        }
        if (data == null || (iMChatRoomMember = (IMChatRoomMember) data.get(i2)) == null) {
            return;
        }
        String account = iMChatRoomMember.getAccount();
        account.getClass();
        long j = Long.parseLong(account);
        Intent intent = new Intent(this, UserInfoActivity.class);
        intent.putExtra("USER_ID", j);
        startActivity(intent);
    }

    @Override // com.tongdaxing.xchat_core.room.view.IRoomManagerView
    public final void queryManagerListSuccess(List list) {
        b1(getString(R.string.room_manager_not_set), 0, list);
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final String r2() {
        String string = getString(R.string.team_admin);
        string.getClass();
        return string;
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}