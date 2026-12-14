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
import com.opensource.svgaplayer.SVGAImageView;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack;
import com.tongdaxing.erban.libcommon.svga.SvgaLoading;
import com.tongdaxing.xchat_core.AppViewModel;
import com.tongdaxing.xchat_core.UriProvider;
import com.tongdaxing.xchat_core.ext.CoroutineScopeExtKt;
import com.tongdaxing.xchat_core.manager.room.AppFlowBus;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.room.bean.RoomInfo;
import com.tongdaxing.xchat_core.room.bean.roompk.UIAudioRoomPkMatchStateBean;
import com.tongdaxing.xchat_core.statistic.FirebaseEventId;
import com.tongdaxing.xchat_core.user.bean.user.UserInfo;
import com.tongdaxing.xchat_core.user.core.user.IUserCore;
import com.tongdaxing.xchat_core.utils.FirebaseStatisticManager;
import com.tongdaxing.xchat_framework.util.util.TimeUtils;
import com.wooya.mobile.base.fragment.BaseMvpDialogFragment;
import com.wooya.mobile.room.roompk.AudioRoomPkStartMatchDialog;
import com.wooya.mobile.room.roompk.presenter.AudioRoomPkPresenter;
import defpackage.dn3;
import defpackage.kc9;
import defpackage.o46;
import defpackage.wp2;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@ev2(AudioRoomPkPresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats)
 */
public final class AudioRoomPkStartMatchDialog extends BaseMvpDialogFragment<o46, AudioRoomPkPresenter> implements o46, kc9 {
    public wp2 i;
    public dn3 j;
    public long k;

    @Override // defpackage.o46
    public final void I2() {
        dismiss();
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpDialogFragment
    public final int getRootLayoutId() {
        return 0;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpDialogFragment
    public final View onBindView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        int i = dn3.g;
        DataBinderMapperImpl dataBinderMapperImpl = r23.a;
        dn3 dn3Var = (dn3) hbe.inflateInternal(layoutInflater, R.layout.dialog_party_room_pk_start_match, viewGroup, false, (Object) null);
        dn3Var.getClass();
        this.j = dn3Var;
        View root = dn3Var.getRoot();
        root.getClass();
        return root;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpDialogFragment
    public final void onCreate(Bundle bundle) {
        Window window;
        Window window2;
        Window window3;
        Window window4;
        super.onCreate(bundle);
        RoomInfo roomInfo = AvRoomDataManager.get().getRoomInfo();
        this.k = roomInfo != null ? roomInfo.getRoomId() : 0L;
        Dialog dialog = getDialog();
        if (dialog != null && (window4 = dialog.getWindow()) != null) {
            window4.setLayout(-1, -2);
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null && (window3 = dialog2.getWindow()) != null) {
            window3.setBackgroundDrawable(new ColorDrawable(0));
        }
        Dialog dialog3 = getDialog();
        if (dialog3 != null && (window2 = dialog3.getWindow()) != null) {
            window2.setWindowAnimations(R.style.WindowBottomAnimationStyle);
        }
        Dialog dialog4 = getDialog();
        if (dialog4 != null && (window = dialog4.getWindow()) != null) {
            window.setGravity(80);
        }
        AppFlowBus appFlowBus = AppFlowBus.INSTANCE;
        long j = this.k;
        ih7 ih7VarA = androidx.lifecycle.c.a(this);
        appFlowBus.initEvent("BUS_EVENT_ROOM_EVENT");
        CoroutineScopeExtKt.launchIo$default(ih7VarA, (dp2) null, new AudioRoomPkStartMatchDialog$onCreate$$inlined$observeRoomEvent$1(j, null, this), 1, (Object) null);
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpDialogFragment
    public final void onDestroyView() {
        wp2 wp2Var = this.i;
        if (wp2Var != null) {
            wp2Var.d(true);
        }
        super.onDestroyView();
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpDialogFragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        UIAudioRoomPkMatchStateBean uIAudioRoomPkMatchStateBean = (UIAudioRoomPkMatchStateBean) AppViewModel.Companion.get().getAudioRoomPkMatchState().d();
        wp2 wp2Var = new wp2(uIAudioRoomPkMatchStateBean != null ? uIAudioRoomPkMatchStateBean.getRemainingTime() : 0L);
        wp2Var.a(this);
        wp2Var.b();
        this.i = wp2Var;
        dn3 dn3Var = this.j;
        if (dn3Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        dn3Var.b.setOnClickListener(new View.OnClickListener() { // from class: of0
            public final void onClick(View view2) {
                this.a.dismiss();
            }
        });
        dn3 dn3Var2 = this.j;
        if (dn3Var2 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        dn3Var2.c.findViewById(R.id.iv_cancel).setOnClickListener(new View.OnClickListener() { // from class: pf0
            public final void onClick(View view2) {
                AudioRoomPkStartMatchDialog audioRoomPkStartMatchDialog = this.a;
                jm3 dialogManager = audioRoomPkStartMatchDialog.getDialogManager();
                if (dialogManager != null) {
                    dialogManager.p();
                }
                final AudioRoomPkPresenter mvpPresenter = audioRoomPkStartMatchDialog.getMvpPresenter();
                if (mvpPresenter != null) {
                    long j = audioRoomPkStartMatchDialog.k;
                    od0 od0Var = mvpPresenter.a;
                    HttpRequestCallBack<Object> httpRequestCallBack = new HttpRequestCallBack<Object>() { // from class: com.wooya.mobile.room.roompk.presenter.AudioRoomPkPresenter$cancelMatchPk$1
                        public final void onFailure(int i, String str) {
                            AudioRoomPkPresenter audioRoomPkPresenter = mvpPresenter;
                            o46 o46Var = (o46) audioRoomPkPresenter.getMvpView();
                            if (o46Var != null) {
                                o46Var.dismissDialog();
                            }
                            o46 o46Var2 = (o46) audioRoomPkPresenter.getMvpView();
                            if (o46Var2 != null) {
                                o46Var2.toast(str);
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
                                o46Var2.I2();
                            }
                            AppViewModel.Companion.get().cancelAudioRoomPkMatchState();
                        }
                    };
                    Map defaultParams = od0Var.getDefaultParams();
                    defaultParams.put("roomId", String.valueOf(j));
                    od0Var.postRequest(UriProvider.audioPkCancel(), defaultParams, httpRequestCallBack);
                }
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Click_Cancel_Match_v1570);
            }
        });
        UserInfo cacheLoginUserInfo = fo2.c(IUserCore.class).getCacheLoginUserInfo();
        String str = cacheLoginUserInfo != null ? cacheLoginUserInfo.avatar : null;
        dn3 dn3Var3 = this.j;
        if (dn3Var3 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        com.tongdaxing.erban.libcommon.glide.a.g(dn3Var3.a, str, true, 0, 4);
        dn3 dn3Var4 = this.j;
        if (dn3Var4 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        SVGAImageView sVGAImageView = dn3Var4.d;
        sVGAImageView.getClass();
        a9b.e(sVGAImageView, "roomAudioPk/ic_room_pk_match.svga", SvgaLoading.SourceType.ASSET, false, 12);
    }

    @Override // defpackage.kc9
    public final void r2(long j) {
        dn3 dn3Var = this.j;
        if (dn3Var != null) {
            dn3Var.e.setText(TimeUtils.getDateTimeString(j, "mm:ss"));
        } else {
            Intrinsics.h("binding");
            throw null;
        }
    }

    @Override // defpackage.kc9
    public final void onCancel() {
    }
}