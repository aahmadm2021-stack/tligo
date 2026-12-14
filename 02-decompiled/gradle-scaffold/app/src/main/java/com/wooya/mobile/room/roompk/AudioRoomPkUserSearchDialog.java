package com.wooya.mobile.room.roompk;

import com.wooya.mobile.R;

import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.databinding.DataBinderMapperImpl;
import androidx.fragment.app.a0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.tongdaxing.xchat_core.AppViewModel;
import com.tongdaxing.xchat_core.ext.CoroutineScopeExtKt;
import com.tongdaxing.xchat_core.manager.room.AppFlowBus;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.room.bean.RoomInfo;
import com.tongdaxing.xchat_core.room.bean.roompk.InvitePkUserInfo;
import com.tongdaxing.xchat_core.room.bean.roompk.UIAudioRoomPkMatchStateBean;
import com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment;
import com.wooya.mobile.room.avroom.widget.msg.KeyBoardEditText;
import com.wooya.mobile.room.roompk.adapter.AudioRoomPkUserListAdapter;
import com.wooya.mobile.room.roompk.presenter.AudioRoomPkPresenter;
import defpackage.o46;
import defpackage.tf0;
import defpackage.zm3;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

@ev2(AudioRoomPkPresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats), PK Team Leader vs Challenger
 */
public final class AudioRoomPkUserSearchDialog extends BaseMvpListStatusDialogFragment<AudioRoomPkUserListAdapter, o46, AudioRoomPkPresenter> implements o46 {
    public os3 f;
    public zm3 g;
    public long h;
    public String i;
    public final io.reactivex.subjects.a j = new io.reactivex.subjects.a();

    @Override // com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public final boolean U6() {
        return false;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public final BaseQuickAdapter W6() {
        AudioRoomPkUserListAdapter audioRoomPkUserListAdapter = new AudioRoomPkUserListAdapter();
        audioRoomPkUserListAdapter.setOnItemChildClickListener(this);
        return audioRoomPkUserListAdapter;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public final void X6() {
        AudioRoomPkPresenter mvpPresenter = getMvpPresenter();
        if (mvpPresenter != null) {
            mvpPresenter.c(this.h, this.i);
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public final void c7() {
        AudioRoomPkPresenter mvpPresenter = getMvpPresenter();
        if (mvpPresenter != null) {
            mvpPresenter.c(this.h, this.i);
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public final void d7() {
        AudioRoomPkPresenter mvpPresenter = getMvpPresenter();
        if (mvpPresenter != null) {
            mvpPresenter.c(this.h, this.i);
        }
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

    public final boolean isCancelable() {
        return true;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final View onBindView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        int i = zm3.c;
        DataBinderMapperImpl dataBinderMapperImpl = r23.a;
        zm3 zm3Var = (zm3) hbe.inflateInternal(layoutInflater, R.layout.dialog_party_room_pk_search, viewGroup, false, (Object) null);
        zm3Var.getClass();
        this.g = zm3Var;
        View root = zm3Var.getRoot();
        root.getClass();
        return root;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final void onCreate(Bundle bundle) {
        Window window;
        super.onCreate(bundle);
        RoomInfo roomInfo = AvRoomDataManager.get().getRoomInfo();
        long roomId = roomInfo != null ? roomInfo.getRoomId() : 0L;
        this.h = roomId;
        AppFlowBus appFlowBus = AppFlowBus.INSTANCE;
        ih7 ih7VarA = androidx.lifecycle.c.a(this);
        appFlowBus.initEvent("BUS_EVENT_ROOM_EVENT");
        CoroutineScopeExtKt.launchIo$default(ih7VarA, (dp2) null, new AudioRoomPkUserSearchDialog$onCreate$$inlined$observeRoomEvent$1(roomId, null, this), 1, (Object) null);
        Dialog dialog = getDialog();
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        window.setSoftInputMode(20);
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment, com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final void onDestroyView() {
        os3 os3Var = this.f;
        if (os3Var != null) {
            os3Var.dispose();
        }
        super.onDestroyView();
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        InvitePkUserInfo invitePkUserInfo;
        AudioRoomPkPresenter mvpPresenter;
        RoomInfo currentRoomInfo;
        List data = ((AudioRoomPkUserListAdapter) this.c).getData();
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
                a0 childFragmentManager = getChildFragmentManager();
                childFragmentManager.getClass();
                audioRoomPkOkCancelDialog2.show(childFragmentManager, "AudioRoomPkOkCancelDialog");
                bool = Boolean.TRUE;
            }
            if (bool != null) {
                return;
            }
        }
        if (invitePkUserInfo.getStatus() == 0 && (mvpPresenter = getMvpPresenter()) != null) {
            AvRoomDataManager avRoomDataManager = AvRoomDataManager.get();
            mvpPresenter.f((avRoomDataManager == null || (currentRoomInfo = avRoomDataManager.getCurrentRoomInfo()) == null) ? 0L : currentRoomInfo.getRoomId(), invitePkUserInfo.getRoomId(), 1, invitePkUserInfo);
        }
        Unit unit = Unit.a;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        this.f = this.j.throttleLast(500L, TimeUnit.MILLISECONDS).subscribe(new xo2(new t(this, 17), 6));
        zm3 zm3Var = this.g;
        if (zm3Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        zm3Var.a.setOnClickListener(new View.OnClickListener() { // from class: sf0
            public final void onClick(View view2) {
                this.a.dismiss();
            }
        });
        zm3 zm3Var2 = this.g;
        if (zm3Var2 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        KeyBoardEditText keyBoardEditText = zm3Var2.b;
        keyBoardEditText.getClass();
        keyBoardEditText.addTextChangedListener(new tf0(this, 0));
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final boolean setOnTouchOutSideCancel() {
        return true;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final void setWindowLayout(Window window) {
        if (window != null) {
            window.setLayout(-1, -2);
        }
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
        if (window != null) {
            window.setWindowAnimations(R.style.WindowBottomAnimationStyle);
        }
        if (window != null) {
            window.setGravity(80);
        }
    }

    @Override // defpackage.o46
    public final void t3(List list) {
        T6(list);
    }
}