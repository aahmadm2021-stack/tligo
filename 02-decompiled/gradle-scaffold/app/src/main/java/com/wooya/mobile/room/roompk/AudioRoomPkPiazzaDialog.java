package com.wooya.mobile.room.roompk;

import com.wooya.mobile.R;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.databinding.DataBinderMapperImpl;
import androidx.fragment.app.a0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack;
import com.tongdaxing.xchat_core.AppViewModel;
import com.tongdaxing.xchat_core.constant.BaseUrl;
import com.tongdaxing.xchat_core.ext.CoroutineScopeExtKt;
import com.tongdaxing.xchat_core.manager.room.AppFlowBus;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.room.bean.RoomInfo;
import com.tongdaxing.xchat_core.room.bean.roompk.InvitePkUserInfo;
import com.tongdaxing.xchat_core.room.bean.roompk.UIAudioRoomPkMatchStateBean;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.tongdaxing.xchat_core.statistic.FirebaseEventId;
import com.tongdaxing.xchat_core.utils.FirebaseStatisticManager;
import com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment;
import com.wooya.mobile.room.roompk.AudioRoomPkPiazzaDialog;
import com.wooya.mobile.room.roompk.AudioRoomPkRecordDialog;
import com.wooya.mobile.room.roompk.AudioRoomPkRuleDialog;
import com.wooya.mobile.room.roompk.AudioRoomPkStartMatchDialog;
import com.wooya.mobile.room.roompk.AudioRoomPkUserListTabDialog;
import com.wooya.mobile.room.roompk.AudioRoomPkUserSearchDialog;
import com.wooya.mobile.room.roompk.adapter.AudioRoomPkRecommandListAdapter;
import com.wooya.mobile.room.roompk.presenter.AudioRoomPkPresenter;
import com.wooya.mobile.ui.web.activity.CommonWebViewActivity;
import defpackage.ge0;
import defpackage.kc0;
import defpackage.o46;
import defpackage.vm3;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@ev2(AudioRoomPkPresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats)
 */
public final class AudioRoomPkPiazzaDialog extends BaseMvpListStatusDialogFragment<AudioRoomPkRecommandListAdapter, o46, AudioRoomPkPresenter> implements o46 {
    public vm3 f;
    public long g;

    @Override // com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public final boolean U6() {
        return false;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public final BaseQuickAdapter W6() {
        AudioRoomPkRecommandListAdapter audioRoomPkRecommandListAdapter = new AudioRoomPkRecommandListAdapter();
        audioRoomPkRecommandListAdapter.setOnItemChildClickListener(this);
        return audioRoomPkRecommandListAdapter;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public final void X6() {
        AudioRoomPkPresenter mvpPresenter = getMvpPresenter();
        if (mvpPresenter != null) {
            mvpPresenter.d(this.e, this.g);
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public final void c7() {
        AudioRoomPkPresenter mvpPresenter = getMvpPresenter();
        if (mvpPresenter != null) {
            mvpPresenter.d(this.e, this.g);
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public final void d7() {
        AudioRoomPkPresenter mvpPresenter = getMvpPresenter();
        if (mvpPresenter != null) {
            mvpPresenter.d(this.e, this.g);
        }
    }

    @Override // defpackage.o46
    public final void h(boolean z) {
        if (isAdded()) {
            AppViewModel.updateAudioRoomPkMatchState$default(AppViewModel.Companion.get(), true, 300L, 0L, (String) null, 0L, (String) null, 60, (Object) null);
            new AudioRoomPkStartMatchDialog().show(getChildFragmentManager(), "AudioRoomPkStartMatchDialog");
        }
    }

    public final boolean isCancelable() {
        return true;
    }

    @Override // defpackage.o46
    public final void j3(String str) {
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
    public final void j4(String str) {
        if (isAdded()) {
            String string = getString(R.string.room_audio_pk_match_fail);
            AudioRoomPkOkCancelDialog2 audioRoomPkOkCancelDialog2 = new AudioRoomPkOkCancelDialog2();
            audioRoomPkOkCancelDialog2.g = null;
            audioRoomPkOkCancelDialog2.f = null;
            Bundle bundle = new Bundle();
            bundle.putString("title", string);
            bundle.putString("tip", str);
            audioRoomPkOkCancelDialog2.setArguments(bundle);
            a0 childFragmentManager = getChildFragmentManager();
            childFragmentManager.getClass();
            audioRoomPkOkCancelDialog2.show(childFragmentManager, "AudioRoomPkOkCancelDialog");
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final View onBindView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        int i = vm3.f;
        DataBinderMapperImpl dataBinderMapperImpl = r23.a;
        vm3 vm3Var = (vm3) hbe.inflateInternal(layoutInflater, R.layout.dialog_party_room_pk_piazza, viewGroup, false, (Object) null);
        vm3Var.getClass();
        this.f = vm3Var;
        View root = vm3Var.getRoot();
        root.getClass();
        return root;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        RoomInfo roomInfo = AvRoomDataManager.get().getRoomInfo();
        long roomId = roomInfo != null ? roomInfo.getRoomId() : 0L;
        this.g = roomId;
        AppFlowBus appFlowBus = AppFlowBus.INSTANCE;
        ih7 ih7VarA = androidx.lifecycle.c.a(this);
        appFlowBus.initEvent("BUS_EVENT_ROOM_EVENT");
        CoroutineScopeExtKt.launchIo$default(ih7VarA, (dp2) null, new AudioRoomPkPiazzaDialog$onCreate$$inlined$observeRoomEvent$1(roomId, null, this), 1, (Object) null);
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        InvitePkUserInfo invitePkUserInfo;
        List data = ((AudioRoomPkRecommandListAdapter) this.c).getData();
        data.getClass();
        if (data.isEmpty() || i < 0 || i >= data.size()) {
            data = null;
        }
        if (data == null || (invitePkUserInfo = (InvitePkUserInfo) data.get(i)) == null || invitePkUserInfo.getStatus() != 2) {
            return;
        }
        String string = getString(R.string.room_audio_pk_sure);
        String string2 = getString(R.string.room_audio_pk_sure_tip);
        kc0 kc0Var = new kc0(getString(R.string.cancel), 10);
        ge0 ge0Var = new ge0(this, invitePkUserInfo, getString(R.string.confirm));
        AudioRoomPkOkCancelDialog audioRoomPkOkCancelDialog = new AudioRoomPkOkCancelDialog();
        audioRoomPkOkCancelDialog.g = kc0Var;
        audioRoomPkOkCancelDialog.f = ge0Var;
        Bundle bundle = new Bundle();
        bundle.putString("title", string);
        bundle.putString("tip", string2);
        audioRoomPkOkCancelDialog.setArguments(bundle);
        a0 childFragmentManager = getChildFragmentManager();
        childFragmentManager.getClass();
        audioRoomPkOkCancelDialog.show(childFragmentManager, "AudioRoomPkOkCancelDialog");
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        vm3 vm3Var = this.f;
        if (vm3Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        vm3Var.c.setOnClickListener(new View.OnClickListener() { // from class: ae0
            public final void onClick(View view2) {
                UIAudioRoomPkMatchStateBean uIAudioRoomPkMatchStateBean = (UIAudioRoomPkMatchStateBean) AppViewModel.Companion.get().getAudioRoomPkMatchState().d();
                AudioRoomPkPiazzaDialog audioRoomPkPiazzaDialog = this.a;
                if (uIAudioRoomPkMatchStateBean == null || uIAudioRoomPkMatchStateBean.getRemainingTime() <= 0) {
                    jm3 dialogManager = audioRoomPkPiazzaDialog.getDialogManager();
                    if (dialogManager != null) {
                        dialogManager.p();
                    }
                    final AudioRoomPkPresenter mvpPresenter = audioRoomPkPiazzaDialog.getMvpPresenter();
                    if (mvpPresenter != null) {
                        mvpPresenter.a.d(audioRoomPkPiazzaDialog.g, new HttpRequestCallBack<Object>() { // from class: com.wooya.mobile.room.roompk.presenter.AudioRoomPkPresenter$startMatchPk$1
                            public final void onFailure(int i, String str) {
                                AudioRoomPkPresenter audioRoomPkPresenter = mvpPresenter;
                                o46 o46Var = (o46) audioRoomPkPresenter.getMvpView();
                                if (o46Var != null) {
                                    o46Var.dismissDialog();
                                }
                                if (i == 10112) {
                                    o46 o46Var2 = (o46) audioRoomPkPresenter.getMvpView();
                                    if (o46Var2 != null) {
                                        o46Var2.h(true);
                                        return;
                                    }
                                    return;
                                }
                                if (i <= 600) {
                                    o46 o46Var3 = (o46) audioRoomPkPresenter.getMvpView();
                                    if (o46Var3 != null) {
                                        o46Var3.toast(str);
                                        return;
                                    }
                                    return;
                                }
                                o46 o46Var4 = (o46) audioRoomPkPresenter.getMvpView();
                                if (o46Var4 != null) {
                                    if (str == null) {
                                        str = UiStateKt.toastDefault;
                                    }
                                    o46Var4.j4(str);
                                }
                            }

                            public final void onSuccess(String str, Object obj) {
                                AudioRoomPkPresenter audioRoomPkPresenter = mvpPresenter;
                                o46 o46Var = (o46) audioRoomPkPresenter.getMvpView();
                                if (o46Var != null) {
                                    o46Var.dismissDialog();
                                }
                                o46 o46Var2 = (o46) audioRoomPkPresenter.getMvpView();
                                if (o46Var2 != null) {
                                    o46Var2.h(true);
                                }
                            }
                        });
                    }
                } else {
                    new AudioRoomPkStartMatchDialog().show(audioRoomPkPiazzaDialog.getChildFragmentManager(), "AudioRoomPkStartMatchDialog");
                }
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Click_on_random_match_v1570);
            }
        });
        vm3 vm3Var2 = this.f;
        if (vm3Var2 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        vm3Var2.a.setOnClickListener(new View.OnClickListener() { // from class: be0
            public final void onClick(View view2) {
                Bundle bundle2 = new Bundle();
                AudioRoomPkUserListTabDialog audioRoomPkUserListTabDialog = new AudioRoomPkUserListTabDialog();
                audioRoomPkUserListTabDialog.setArguments(bundle2);
                audioRoomPkUserListTabDialog.show(this.a.getChildFragmentManager(), "AudioRoomPkUserListTabDialog");
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Click_on_friend_match_v1570);
            }
        });
        vm3 vm3Var3 = this.f;
        if (vm3Var3 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        vm3Var3.b.setOnClickListener(new View.OnClickListener() { // from class: ce0
            public final void onClick(View view2) {
                AudioRoomPkRuleDialog audioRoomPkRuleDialog = new AudioRoomPkRuleDialog();
                a0 childFragmentManager = this.a.getChildFragmentManager();
                childFragmentManager.getClass();
                audioRoomPkRuleDialog.show(childFragmentManager, "AudioRoomPkRuleDialog");
            }
        });
        vm3 vm3Var4 = this.f;
        if (vm3Var4 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        vm3Var4.d.setOnClickListener(new View.OnClickListener() { // from class: de0
            public final void onClick(View view2) {
                AudioRoomPkRecordDialog audioRoomPkRecordDialog = new AudioRoomPkRecordDialog();
                a0 childFragmentManager = this.a.getChildFragmentManager();
                childFragmentManager.getClass();
                audioRoomPkRecordDialog.show(childFragmentManager, "AudioRoomPkRecordDialog");
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Click_history_icon_v1570);
            }
        });
        vm3 vm3Var5 = this.f;
        if (vm3Var5 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        vm3Var5.e.setOnClickListener(new View.OnClickListener() { // from class: ee0
            public final void onClick(View view2) {
                AudioRoomPkUserSearchDialog audioRoomPkUserSearchDialog = new AudioRoomPkUserSearchDialog();
                a0 childFragmentManager = this.a.getChildFragmentManager();
                childFragmentManager.getClass();
                audioRoomPkUserSearchDialog.show(childFragmentManager, "AudioRoomPkRecordDialog");
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Click_to_search_v1570);
            }
        });
        vm3 vm3Var6 = this.f;
        if (vm3Var6 != null) {
            vm3Var6.b.setOnClickListener(new View.OnClickListener() { // from class: fe0
                public final void onClick(View view2) {
                    int i = CommonWebViewActivity.S;
                    Context contextRequireContext = this.a.requireContext();
                    contextRequireContext.getClass();
                    f18.H0(contextRequireContext, BaseUrl.AUDIO_ROOM_PK_HELP);
                }
            });
        } else {
            Intrinsics.h("binding");
            throw null;
        }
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