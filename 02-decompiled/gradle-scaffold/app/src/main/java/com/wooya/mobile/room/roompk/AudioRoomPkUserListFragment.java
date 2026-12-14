package com.wooya.mobile.room.roompk;

import com.wooya.mobile.R;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.a0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack;
import com.tongdaxing.xchat_core.AppViewModel;
import com.tongdaxing.xchat_core.UriProvider;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.room.bean.RoomInfo;
import com.tongdaxing.xchat_core.room.bean.roompk.InvitePkUserInfo;
import com.tongdaxing.xchat_core.room.bean.roompk.UIAudioRoomPkMatchStateBean;
import com.wooya.mobile.base.fragment.BaseMvpListFragment;
import com.wooya.mobile.room.roompk.AudioRoomPkUserListFragment;
import com.wooya.mobile.room.roompk.adapter.AudioRoomPkUserListAdapter;
import com.wooya.mobile.room.roompk.presenter.AudioRoomPkPresenter;
import defpackage.gs7;
import defpackage.o46;
import defpackage.od0;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

@ev2(AudioRoomPkPresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats), PK Team Leader vs Challenger
 */
public final class AudioRoomPkUserListFragment extends BaseMvpListFragment<AudioRoomPkUserListAdapter, o46, AudioRoomPkPresenter> implements o46, BaseQuickAdapter.OnItemClickListener, BaseQuickAdapter.OnItemChildClickListener {
    public final ta7 f;
    public final ta7 g;
    public boolean h;

    public AudioRoomPkUserListFragment() {
        final int i = 0;
        this.f = kotlin.a.b(new Function0(this) { // from class: qf0
            public final /* synthetic */ AudioRoomPkUserListFragment b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i2 = i;
                AudioRoomPkUserListFragment audioRoomPkUserListFragment = this.b;
                switch (i2) {
                    case 0:
                        Bundle arguments = audioRoomPkUserListFragment.getArguments();
                        return Integer.valueOf(arguments != null ? arguments.getInt("type") : 0);
                    default:
                        Bundle arguments2 = audioRoomPkUserListFragment.getArguments();
                        return Long.valueOf(arguments2 != null ? arguments2.getLong("roomId") : 0L);
                }
            }
        });
        final int i2 = 1;
        this.g = kotlin.a.b(new Function0(this) { // from class: qf0
            public final /* synthetic */ AudioRoomPkUserListFragment b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i3 = i2;
                AudioRoomPkUserListFragment audioRoomPkUserListFragment = this.b;
                switch (i3) {
                    case 0:
                        Bundle arguments = audioRoomPkUserListFragment.getArguments();
                        return Integer.valueOf(arguments != null ? arguments.getInt("type") : 0);
                    default:
                        Bundle arguments2 = audioRoomPkUserListFragment.getArguments();
                        return Long.valueOf(arguments2 != null ? arguments2.getLong("roomId") : 0L);
                }
            }
        });
    }

    public final boolean U6() {
        return false;
    }

    public final BaseQuickAdapter W6() {
        AudioRoomPkUserListAdapter audioRoomPkUserListAdapter = new AudioRoomPkUserListAdapter();
        audioRoomPkUserListAdapter.setOnItemChildClickListener(this);
        return audioRoomPkUserListAdapter;
    }

    public final void Y6() {
        f7();
    }

    public final void c7() {
        f7();
    }

    public final void d7() {
        f7();
    }

    @Override // defpackage.o46
    public final void e4(String str) {
        AudioRoomPkOkCancelDialog2 audioRoomPkOkCancelDialog2 = new AudioRoomPkOkCancelDialog2();
        audioRoomPkOkCancelDialog2.g = null;
        audioRoomPkOkCancelDialog2.f = null;
        Bundle bundle = new Bundle();
        bundle.putString("title", (String) null);
        bundle.putString("tip", str);
        audioRoomPkOkCancelDialog2.setArguments(bundle);
        a0 childFragmentManager = getChildFragmentManager();
        childFragmentManager.getClass();
        audioRoomPkOkCancelDialog2.show(childFragmentManager, "AudioRoomPkOkCancelDialog");
        f7();
    }

    public final void f7() {
        int iIntValue = ((Number) this.f.getValue()).intValue();
        ta7 ta7Var = this.g;
        if (iIntValue == 0) {
            final AudioRoomPkPresenter mvpPresenter = getMvpPresenter();
            long jLongValue = ((Number) ta7Var.getValue()).longValue();
            int i = ((BaseMvpListFragment) this).e;
            od0 od0Var = mvpPresenter.a;
            HttpRequestCallBack<List<? extends InvitePkUserInfo>> httpRequestCallBack = new HttpRequestCallBack<List<? extends InvitePkUserInfo>>() { // from class: com.wooya.mobile.room.roompk.presenter.AudioRoomPkPresenter$getPkFollowList$1
                public final void onFailure(int i2, String str) {
                    str.getClass();
                    AudioRoomPkPresenter audioRoomPkPresenter = mvpPresenter;
                    o46 o46Var = (o46) audioRoomPkPresenter.getMvpView();
                    if (o46Var != null) {
                        o46Var.dismissDialog();
                    }
                    o46 o46Var2 = (o46) audioRoomPkPresenter.getMvpView();
                    if (o46Var2 != null) {
                        o46Var2.t3(null);
                    }
                }

                public final void onSuccess(String str, Object obj) {
                    List list = (List) obj;
                    AudioRoomPkPresenter audioRoomPkPresenter = mvpPresenter;
                    o46 o46Var = (o46) audioRoomPkPresenter.getMvpView();
                    if (o46Var != null) {
                        o46Var.dismissDialog();
                    }
                    o46 o46Var2 = (o46) audioRoomPkPresenter.getMvpView();
                    if (o46Var2 != null) {
                        o46Var2.t3(list);
                    }
                }
            };
            od0Var.getClass();
            Map defaultParams = od0Var.getDefaultParams();
            tbc.l(i, "pageNo", gs7.j(jLongValue, defaultParams, "roomId", i), "pageNum", defaultParams);
            defaultParams.put("pageSize", "20");
            od0Var.getRequest(UriProvider.audioPkFollowList(), defaultParams, httpRequestCallBack);
            return;
        }
        if (iIntValue != 1) {
            return;
        }
        final AudioRoomPkPresenter mvpPresenter2 = getMvpPresenter();
        long jLongValue2 = ((Number) ta7Var.getValue()).longValue();
        int i2 = ((BaseMvpListFragment) this).e;
        od0 od0Var2 = mvpPresenter2.a;
        HttpRequestCallBack<List<? extends InvitePkUserInfo>> httpRequestCallBack2 = new HttpRequestCallBack<List<? extends InvitePkUserInfo>>() { // from class: com.wooya.mobile.room.roompk.presenter.AudioRoomPkPresenter$getAgencyList$1
            public final void onFailure(int i3, String str) {
                str.getClass();
                AudioRoomPkPresenter audioRoomPkPresenter = mvpPresenter2;
                o46 o46Var = (o46) audioRoomPkPresenter.getMvpView();
                if (o46Var != null) {
                    o46Var.dismissDialog();
                }
                o46 o46Var2 = (o46) audioRoomPkPresenter.getMvpView();
                if (o46Var2 != null) {
                    o46Var2.t3(null);
                }
            }

            public final void onSuccess(String str, Object obj) {
                List list = (List) obj;
                AudioRoomPkPresenter audioRoomPkPresenter = mvpPresenter2;
                o46 o46Var = (o46) audioRoomPkPresenter.getMvpView();
                if (o46Var != null) {
                    o46Var.dismissDialog();
                }
                o46 o46Var2 = (o46) audioRoomPkPresenter.getMvpView();
                if (o46Var2 != null) {
                    o46Var2.t3(list);
                }
            }
        };
        od0Var2.getClass();
        Map defaultParams2 = od0Var2.getDefaultParams();
        tbc.l(i2, "pageNo", gs7.j(jLongValue2, defaultParams2, "roomId", i2), "pageNum", defaultParams2);
        defaultParams2.put("pageSize", "20");
        od0Var2.getRequest(UriProvider.audioPkAgencyList(), defaultParams2, httpRequestCallBack2);
    }

    @Override // defpackage.o46
    public final void i6(InvitePkUserInfo invitePkUserInfo, long j) {
        RoomInfo currentRoomInfo;
        AppViewModel.Companion.get().updateAudioRoomPkMatchState(false, 60L, invitePkUserInfo.getUid(), invitePkUserInfo.getAvatar(), invitePkUserInfo.getRoomId(), invitePkUserInfo.getNick());
        AvRoomDataManager avRoomDataManager = AvRoomDataManager.get();
        long roomId = (avRoomDataManager == null || (currentRoomInfo = avRoomDataManager.getCurrentRoomInfo()) == null) ? 0L : currentRoomInfo.getRoomId();
        String avatar = invitePkUserInfo.getAvatar();
        Bundle bundleD = pze.d(roomId, "roomId");
        bundleD.putLong("inviteRoomId", j);
        bundleD.putLong("countDown", 60000L);
        bundleD.putString("head", avatar);
        AudioRoomPkInvateWaitTimeDialog audioRoomPkInvateWaitTimeDialog = new AudioRoomPkInvateWaitTimeDialog();
        audioRoomPkInvateWaitTimeDialog.setArguments(bundleD);
        audioRoomPkInvateWaitTimeDialog.show(getChildFragmentManager(), "AudioRoomPkInvateWaitTimeDialog");
    }

    public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        InvitePkUserInfo invitePkUserInfo;
        RoomInfo currentRoomInfo;
        List data = ((AudioRoomPkUserListAdapter) ((BaseMvpListFragment) this).c).getData();
        data.getClass();
        Boolean bool = null;
        if (data.isEmpty() || i < 0 || i >= data.size()) {
            data = null;
        }
        if (data == null || (invitePkUserInfo = (InvitePkUserInfo) data.get(i)) == null) {
            return;
        }
        UIAudioRoomPkMatchStateBean uIAudioRoomPkMatchStateBean = (UIAudioRoomPkMatchStateBean) AppViewModel.Companion.get().getAudioRoomPkMatchState().d();
        if (uIAudioRoomPkMatchStateBean != null) {
            if (uIAudioRoomPkMatchStateBean.getMatchEndTime() > System.currentTimeMillis()) {
                String string = uIAudioRoomPkMatchStateBean.isRandom() ? getString(R.string.room_audio_pk_in_random_match) : getString(R.string.room_audio_pk_in_friend_invate);
                AudioRoomPkOkCancelDialog2 audioRoomPkOkCancelDialog2 = new AudioRoomPkOkCancelDialog2();
                audioRoomPkOkCancelDialog2.g = null;
                audioRoomPkOkCancelDialog2.f = null;
                Bundle bundle = new Bundle();
                bundle.putString("title", string);
                bundle.putString("tip", (String) null);
                audioRoomPkOkCancelDialog2.setArguments(bundle);
                showDialogFragment(audioRoomPkOkCancelDialog2);
                bool = Boolean.TRUE;
            }
            if (bool != null) {
                return;
            }
        }
        if (invitePkUserInfo.getStatus() == 0) {
            jm3 dialogManager = getDialogManager();
            if (dialogManager != null) {
                dialogManager.p();
            }
            AudioRoomPkPresenter mvpPresenter = getMvpPresenter();
            AvRoomDataManager avRoomDataManager = AvRoomDataManager.get();
            mvpPresenter.f((avRoomDataManager == null || (currentRoomInfo = avRoomDataManager.getCurrentRoomInfo()) == null) ? 0L : currentRoomInfo.getRoomId(), invitePkUserInfo.getRoomId(), 1, invitePkUserInfo);
        }
        Unit unit = Unit.a;
    }

    public final void onResume() {
        super/*com.hule.core.mvp.base.AbstractMvpFragment*/.onResume();
        if (this.h) {
            return;
        }
        this.h = true;
        f7();
    }

    @Override // defpackage.o46
    public final void t3(List list) {
        T6(list);
    }

    public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
    }
}