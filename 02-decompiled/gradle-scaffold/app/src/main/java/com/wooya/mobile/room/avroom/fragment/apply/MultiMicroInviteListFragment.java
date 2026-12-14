package com.wooya.mobile.room.avroom.fragment.apply;

import com.wooya.mobile.R;

import android.os.Bundle;
import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.tongdaxing.xchat_core.bean.IMChatRoomMember;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.room.bean.RoomInfo;
import com.tongdaxing.xchat_core.room.presenter.RoomInvitePresenter;
import com.tongdaxing.xchat_core.room.view.IRoomInviteView;
import com.wooya.mobile.base.fragment.BaseMvpListFragment;
import com.wooya.mobile.room.avroom.adapter.multi.MultiRoomInviteAdapter;
import java.util.List;
import kotlin.Metadata;

@ev2(RoomInvitePresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats)
 */
public final class MultiMicroInviteListFragment extends BaseMvpListFragment<MultiRoomInviteAdapter, IRoomInviteView, RoomInvitePresenter> implements IRoomInviteView, BaseQuickAdapter.OnItemChildClickListener {
    public int f = -2;

    public final BaseQuickAdapter W6() {
        return new MultiRoomInviteAdapter();
    }

    public final void X6() {
        ((MultiRoomInviteAdapter) ((BaseMvpListFragment) this).c).setOnItemChildClickListener(this);
    }

    public final void e7(boolean z) {
        int size = 0;
        if (z) {
            getMvpPresenter().requestChatMemberByPage(0);
            return;
        }
        RoomInvitePresenter mvpPresenter = getMvpPresenter();
        BaseQuickAdapter baseQuickAdapter = ((BaseMvpListFragment) this).c;
        if (baseQuickAdapter != null && !sxe.E(((MultiRoomInviteAdapter) baseQuickAdapter).getData())) {
            size = ((MultiRoomInviteAdapter) ((BaseMvpListFragment) this).c).getData().size() + 1;
        }
        mvpPresenter.requestChatMemberByPage(size);
    }

    public final void onInitArguments(Bundle bundle) {
        Bundle arguments = getArguments();
        this.f = arguments != null ? arguments.getInt("INVITE_MICRO_POSITION", -2) : -2;
    }

    @Override // com.tongdaxing.xchat_core.room.view.IRoomInviteView
    public final void onInviteUserUpMicroStateChanged(IMChatRoomMember iMChatRoomMember, int i) {
        iMChatRoomMember.getClass();
        MultiRoomInviteAdapter multiRoomInviteAdapter = (MultiRoomInviteAdapter) ((BaseMvpListFragment) this).c;
        if (multiRoomInviteAdapter != null) {
            iMChatRoomMember.getClass();
            iMChatRoomMember.setTerminalTime(System.currentTimeMillis() + 20000);
            multiRoomInviteAdapter.setData(i, iMChatRoomMember);
        }
    }

    public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        IMChatRoomMember iMChatRoomMember;
        if (b7()) {
            return;
        }
        List data = ((MultiRoomInviteAdapter) ((BaseMvpListFragment) this).c).getData();
        data.getClass();
        if (data.isEmpty() || i < 0 || i >= data.size()) {
            data = null;
        }
        if (data == null || (iMChatRoomMember = (IMChatRoomMember) data.get(i)) == null) {
            return;
        }
        if (AvRoomDataManager.get().isOnMic(iMChatRoomMember.getAccount())) {
            toast(getString(R.string.user_already_on_micro));
            return;
        }
        RoomInfo currentRoomInfo = AvRoomDataManager.get().getCurrentRoomInfo();
        if (currentRoomInfo != null) {
            if (this.f != -2 && AvRoomDataManager.get().isHaveMemberOnMultiVideoRoomMicroPosition(this.f)) {
                getMvpPresenter().notifyUserOperator(iMChatRoomMember, this.f, currentRoomInfo, i);
                return;
            }
            int iFindMultiMicroFreePosition = AvRoomDataManager.get().findMultiMicroFreePosition();
            Number numberValueOf = iFindMultiMicroFreePosition != Integer.MIN_VALUE ? Integer.valueOf(iFindMultiMicroFreePosition) : null;
            if (numberValueOf != null) {
                getMvpPresenter().notifyUserOperator(iMChatRoomMember, numberValueOf.intValue(), currentRoomInfo, i);
            } else {
                toast(getString(R.string.no_empty_mic));
            }
        }
    }

    public final void onLazyLoadData() {
        getMvpPresenter().requestChatMemberByPage(0);
    }

    @Override // com.tongdaxing.xchat_core.room.view.IRoomInviteView
    public final void onRequestMemberListResult(List list) {
        S6(getString(R.string.invite_mic_no_people), 0, list);
    }
}