package com.wooya.mobile.room.avroom.activity;

import com.wooya.mobile.R;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.c;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.tongdaxing.xchat_core.bean.IMChatRoomMember;
import com.tongdaxing.xchat_core.ext.CoroutineScopeExtKt;
import com.tongdaxing.xchat_core.manager.room.AppFlowBus;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.manager.room.IMNetEaseManager;
import com.tongdaxing.xchat_core.room.bean.RoomInfo;
import com.tongdaxing.xchat_core.room.presenter.RoomInvitePresenter;
import com.tongdaxing.xchat_core.room.view.IRoomInviteView;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.wooya.mobile.base.activity.BaseMvpListActivity;
import com.wooya.mobile.room.avroom.adapter.func.RoomInviteAdapter;
import defpackage.gx0;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;

@ev2(RoomInvitePresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Host vs Audience
 * Detected Roles: Self / Owner View, Host / Room Owner vs Audience
 * Self / Owner View Signals: isOwner
 * Domain Role Signals: micPosition
 * Key Role Branches:
 *   - L88 [Self vs Other]: if (AvRoomDataManager.get().isOwner(iMChatRoomMember.getAccount())) {
 */
public final class RoomInviteActivity extends BaseMvpListActivity<RoomInviteAdapter, IRoomInviteView, RoomInvitePresenter> implements IRoomInviteView {
    public static final /* synthetic */ int l = 0;
    public int i;
    public int j;
    public final String k = "RoomInviteActivity";

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final BaseQuickAdapter B1() {
        getIntent().getLongExtra("roomId", 0L);
        RoomInviteAdapter roomInviteAdapter = new RoomInviteAdapter(R.layout.room_invite_list_item_layout);
        roomInviteAdapter.a = this;
        return roomInviteAdapter;
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void L1() {
        BaseQuickAdapter baseQuickAdapter = this.c;
        baseQuickAdapter.getClass();
        ((RoomInviteAdapter) baseQuickAdapter).setOnItemClickListener(this);
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void Q1(Intent intent) {
        intent.getClass();
        this.i = intent.getIntExtra("position", Integer.MIN_VALUE);
        this.j = intent.getIntExtra("TYPE", 3);
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void S1() {
        RoomInvitePresenter mvpPresenter = getMvpPresenter();
        mvpPresenter.getClass();
        mvpPresenter.requestChatMemberByPage(0);
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        AppFlowBus appFlowBus = AppFlowBus.INSTANCE;
        long longExtra = getIntent().getLongExtra("roomId", 0L);
        ih7 ih7VarA = c.a(this);
        appFlowBus.initEvent("BUS_EVENT_ROOM_EVENT");
        CoroutineScopeExtKt.launchIo$default(ih7VarA, (dp2) null, new RoomInviteActivity$onCreate$$inlined$observeRoomEvent$1(longExtra, null, this), 1, (Object) null);
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00fb  */
    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        RoomInfo currentRoomInfo;
        view.getClass();
        if (X0()) {
            return;
        }
        BaseQuickAdapter baseQuickAdapter2 = this.c;
        baseQuickAdapter2.getClass();
        IMChatRoomMember iMChatRoomMember = (IMChatRoomMember) ((RoomInviteAdapter) baseQuickAdapter2).getData().get(i);
        if (iMChatRoomMember == null || (currentRoomInfo = AvRoomDataManager.get().getCurrentRoomInfo()) == null) {
            return;
        }
        int i2 = this.j;
        if (i2 == 3) {
            if (AvRoomDataManager.get().isOwner(iMChatRoomMember.getAccount())) { // [ROLE: Self vs Other]
                int i3 = this.i;
                int roomType = currentRoomInfo.getRoomType();
                long roomId = currentRoomInfo.getRoomId();
                StringBuilder sbQ = ric.q(i3, roomType, "do operateUpMicro -- micPosition : ", " ; roomType : ", " ; roomId : ");
                sbQ.append(roomId);
                wt6.Y(this.k, sbQ.toString(), new long[]{701, 400});
                new com.wooya.mobile.room.model.a().p(this.i, false, -1L, (gx0) null);
            } else {
                IMNetEaseManager iMNetEaseManager = IMNetEaseManager.get();
                String account = iMChatRoomMember.getAccount();
                account.getClass();
                iMNetEaseManager.inviteMicroPhoneBySdk(Long.parseLong(account), this.i, currentRoomInfo.getRoomId());
            }
        } else if (i2 == 8) {
            if (AvRoomDataManager.get().isOnMic(iMChatRoomMember.getAccount())) {
                toast(getString(R.string.user_already_on_micro));
                return;
            }
            RoomInfo currentRoomInfo2 = AvRoomDataManager.get().getCurrentRoomInfo();
            if (currentRoomInfo2 != null) {
                if (this.i == -2 || !AvRoomDataManager.get().isHaveMemberOnMultiVideoRoomMicroPosition(this.i)) {
                    int iFindMultiMicroFreePosition = AvRoomDataManager.get().findMultiMicroFreePosition();
                    Number numberValueOf = Integer.valueOf(iFindMultiMicroFreePosition);
                    Unit unit = null;
                    if (iFindMultiMicroFreePosition == Integer.MIN_VALUE) {
                        numberValueOf = null;
                    }
                    if (numberValueOf != null) {
                        int iIntValue = numberValueOf.intValue();
                        RoomInvitePresenter mvpPresenter = getMvpPresenter();
                        if (mvpPresenter != null) {
                            mvpPresenter.notifyUserOperator(iMChatRoomMember, iIntValue, currentRoomInfo2, i);
                            unit = Unit.a;
                        }
                        if (unit == null) {
                            toast(getString(R.string.no_empty_mic));
                        }
                    } else {
                        toast(getString(R.string.no_empty_mic));
                    }
                } else {
                    RoomInvitePresenter mvpPresenter2 = getMvpPresenter();
                    if (mvpPresenter2 != null) {
                        mvpPresenter2.notifyUserOperator(iMChatRoomMember, this.i, currentRoomInfo2, i);
                    }
                }
            }
        }
        finish();
    }

    @Override // com.tongdaxing.xchat_core.room.view.IRoomInviteView
    public final void onRequestMemberListResult(List list) {
        b1(getString(R.string.invite_mic_no_people), 0, list);
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void p2(boolean z) {
        int size = 0;
        if (z) {
            RoomInvitePresenter mvpPresenter = getMvpPresenter();
            mvpPresenter.getClass();
            mvpPresenter.requestChatMemberByPage(0);
            return;
        }
        RoomInvitePresenter mvpPresenter2 = getMvpPresenter();
        mvpPresenter2.getClass();
        RoomInvitePresenter roomInvitePresenter = mvpPresenter2;
        BaseQuickAdapter baseQuickAdapter = this.c;
        if (baseQuickAdapter != null && !sxe.E(((RoomInviteAdapter) baseQuickAdapter).getData())) {
            BaseQuickAdapter baseQuickAdapter2 = this.c;
            baseQuickAdapter2.getClass();
            size = ((RoomInviteAdapter) baseQuickAdapter2).getData().size() + 1;
        }
        roomInvitePresenter.requestChatMemberByPage(size);
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final String r2() {
        String string = getString(R.string.title_online);
        string.getClass();
        return string;
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}