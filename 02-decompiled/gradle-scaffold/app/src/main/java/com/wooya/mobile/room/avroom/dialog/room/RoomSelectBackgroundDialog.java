package com.wooya.mobile.room.avroom.dialog.room;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack;
import com.tongdaxing.xchat_core.R;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.room.bean.ChatSelectBackgroundInfo;
import com.tongdaxing.xchat_core.room.bean.RoomInfo;
import com.tongdaxing.xchat_core.room.model.RoomSettingsModel;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment;
import com.wooya.mobile.room.avroom.activity.CustomRoomBackgroundActivity;
import com.wooya.mobile.room.avroom.adapter.set.RoomSelectBackgroundAdapter;
import com.wooya.mobile.room.avroom.dialog.room.RoomSelectBackgroundDialog;
import com.wooya.mobile.room.layoutmanager.NoBugGridLayoutManager;
import com.wooya.mobile.room.presenter.audio.CustomRoomBackgroundPresenter;
import defpackage.sn3;
import defpackage.t66;
import io.agora.rtc2.RtcEngineConfig;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@ev2(CustomRoomBackgroundPresenter.class)
public final class RoomSelectBackgroundDialog extends BaseMvpListStatusDialogFragment<RoomSelectBackgroundAdapter, t66, CustomRoomBackgroundPresenter> implements t66 {
    public sn3 f;
    public ChatSelectBackgroundInfo g;
    public final ta7 h;
    public final ta7 i;

    public RoomSelectBackgroundDialog() {
        final int i = 0;
        this.h = kotlin.a.b(new Function0(this) { // from class: a2b
            public final /* synthetic */ RoomSelectBackgroundDialog b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i2 = i;
                RoomSelectBackgroundDialog roomSelectBackgroundDialog = this.b;
                switch (i2) {
                    case 0:
                        Bundle arguments = roomSelectBackgroundDialog.getArguments();
                        return Long.valueOf(arguments != null ? arguments.getLong("roomId") : 0L);
                    default:
                        Bundle arguments2 = roomSelectBackgroundDialog.getArguments();
                        if (arguments2 != null) {
                            return arguments2.getString("backPic");
                        }
                        return null;
                }
            }
        });
        final int i2 = 1;
        this.i = kotlin.a.b(new Function0(this) { // from class: a2b
            public final /* synthetic */ RoomSelectBackgroundDialog b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i3 = i2;
                RoomSelectBackgroundDialog roomSelectBackgroundDialog = this.b;
                switch (i3) {
                    case 0:
                        Bundle arguments = roomSelectBackgroundDialog.getArguments();
                        return Long.valueOf(arguments != null ? arguments.getLong("roomId") : 0L);
                    default:
                        Bundle arguments2 = roomSelectBackgroundDialog.getArguments();
                        if (arguments2 != null) {
                            return arguments2.getString("backPic");
                        }
                        return null;
                }
            }
        });
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public final boolean U6() {
        return false;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public final BaseQuickAdapter W6() {
        String str = (String) this.i.getValue();
        if (str == null) {
            str = UiStateKt.toastDefault;
        }
        RoomSelectBackgroundAdapter roomSelectBackgroundAdapter = new RoomSelectBackgroundAdapter(str);
        roomSelectBackgroundAdapter.setOnItemClickListener(this);
        return roomSelectBackgroundAdapter;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public final RecyclerView.LayoutManager Y6() {
        Context contextRequireContext = requireContext();
        contextRequireContext.getClass();
        return new NoBugGridLayoutManager(contextRequireContext, 3);
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public final void d7() {
        CustomRoomBackgroundPresenter mvpPresenter = getMvpPresenter();
        if (mvpPresenter != null) {
            mvpPresenter.c(((Number) this.h.getValue()).longValue());
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final View onBindView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        sn3 sn3VarBind = sn3.bind(layoutInflater.inflate(R.layout.dialog_room_seelct_background, viewGroup, false));
        sn3VarBind.getClass();
        this.f = sn3VarBind;
        FrameLayout frameLayout = sn3VarBind.a;
        frameLayout.getClass();
        return frameLayout;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        ChatSelectBackgroundInfo chatSelectBackgroundInfo;
        List data = this.c.getData();
        data.getClass();
        if (data.isEmpty() || i < 0 || i >= data.size()) {
            data = null;
        }
        if (data == null || (chatSelectBackgroundInfo = (ChatSelectBackgroundInfo) data.get(i)) == null) {
            return;
        }
        if (chatSelectBackgroundInfo.getItemType() != 0) {
            int i2 = CustomRoomBackgroundActivity.h;
            Context contextRequireContext = requireContext();
            contextRequireContext.getClass();
            e18.R(contextRequireContext, ((Number) this.h.getValue()).longValue());
            return;
        }
        this.g = chatSelectBackgroundInfo;
        RoomSelectBackgroundAdapter roomSelectBackgroundAdapter = this.c;
        roomSelectBackgroundAdapter.getClass();
        String str = chatSelectBackgroundInfo.id;
        str.getClass();
        roomSelectBackgroundAdapter.a = str;
        roomSelectBackgroundAdapter.notifyItemRangeChanged(0, roomSelectBackgroundAdapter.getData().size());
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment, com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final void onLoadData() {
        CustomRoomBackgroundPresenter mvpPresenter = getMvpPresenter();
        if (mvpPresenter != null) {
            mvpPresenter.c(((Number) this.h.getValue()).longValue());
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        sn3 sn3Var = this.f;
        if (sn3Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        sn3Var.b.setOnClickListener(new View.OnClickListener() { // from class: x1b
            public final void onClick(View view2) {
                RoomInfo currentRoomInfo = AvRoomDataManager.get().getCurrentRoomInfo();
                RoomSelectBackgroundDialog roomSelectBackgroundDialog = this.a;
                ChatSelectBackgroundInfo chatSelectBackgroundInfo = roomSelectBackgroundDialog.g;
                if (currentRoomInfo == null) {
                    if (chatSelectBackgroundInfo != null) {
                        Bundle bundle2 = new Bundle();
                        bundle2.putString("RoomSelectBackgroundDialog_RESULT_URL", chatSelectBackgroundInfo.picUrl);
                        bundle2.putString("RoomSelectBackgroundDialog_RESULT_VGG_URL", chatSelectBackgroundInfo.getVggUrl());
                        bundle2.putString("RoomSelectBackgroundDialog_RESULT_ID", chatSelectBackgroundInfo.id);
                        Unit unit = Unit.a;
                        roomSelectBackgroundDialog.getParentFragmentManager().f0(bundle2, "RoomSelectBackgroundDialog_RESULT");
                    }
                    roomSelectBackgroundDialog.dismiss();
                    return;
                }
                if (chatSelectBackgroundInfo == null) {
                    roomSelectBackgroundDialog.dismiss();
                    return;
                }
                String title = currentRoomInfo.getTitle();
                String str = currentRoomInfo.roomPwd;
                ChatSelectBackgroundInfo chatSelectBackgroundInfo2 = roomSelectBackgroundDialog.g;
                String str2 = chatSelectBackgroundInfo2 != null ? chatSelectBackgroundInfo2.id : null;
                int giftEffectSwitch = currentRoomInfo.getGiftEffectSwitch();
                int seats = currentRoomInfo.getSeats();
                jm3 dialogManager = roomSelectBackgroundDialog.getDialogManager();
                if (dialogManager != null) {
                    dialogManager.p();
                }
                int i = currentRoomInfo.isUnBlockGiftMsg() ? 1 : 2;
                int i2 = !currentRoomInfo.isOpenedPublicChatSwitch() ? 1 : 0;
                final CustomRoomBackgroundPresenter mvpPresenter = roomSelectBackgroundDialog.getMvpPresenter();
                if (mvpPresenter != null) {
                    ((RoomSettingsModel) mvpPresenter.b.getValue()).updateRoomInfo(currentRoomInfo, title, str, null, str2, giftEffectSwitch, i, i2, seats, currentRoomInfo.getRobotSwitch(), null, new HttpRequestCallBack<RoomInfo>() { // from class: com.wooya.mobile.room.presenter.audio.CustomRoomBackgroundPresenter$updateRoomInfo$1
                        public final void onFailure(int i3, String str3) {
                            t66 t66Var = (t66) mvpPresenter.getMvpView();
                            if (t66Var != null) {
                                t66Var.dismissDialog();
                                t66Var.toast(str3);
                            }
                        }

                        public final void onSuccess(String str3, Object obj) {
                            Unit unit2;
                            RoomInfo roomInfo = (RoomInfo) obj;
                            CustomRoomBackgroundPresenter customRoomBackgroundPresenter = mvpPresenter;
                            t66 t66Var = (t66) customRoomBackgroundPresenter.getMvpView();
                            if (t66Var != null) {
                                t66Var.dismissDialog();
                            }
                            if (roomInfo != null) {
                                t66 t66Var2 = (t66) customRoomBackgroundPresenter.getMvpView();
                                if (t66Var2 != null) {
                                    t66Var2.u4();
                                    t66Var2.toast(R.string.save_success);
                                    unit2 = Unit.a;
                                } else {
                                    unit2 = null;
                                }
                                if (unit2 != null) {
                                    return;
                                }
                            }
                            t66 t66Var3 = (t66) customRoomBackgroundPresenter.getMvpView();
                            if (t66Var3 != null) {
                                t66Var3.toast(str3);
                                Unit unit3 = Unit.a;
                            }
                        }
                    }, (RtcEngineConfig.AreaCode.AREA_CODE_RU & RtcEngineConfig.AreaCode.AREA_CODE_RU) != 0 ? null : null);
                }
            }
        });
        sn3 sn3Var2 = this.f;
        if (sn3Var2 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        sn3Var2.c.setOnClickListener(new View.OnClickListener() { // from class: y1b
            public final void onClick(View view2) {
                this.a.dismiss();
            }
        });
        sn3 sn3Var3 = this.f;
        if (sn3Var3 != null) {
            sn3Var3.d.setOnClickListener(new View.OnClickListener() { // from class: z1b
                public final void onClick(View view2) {
                    int i = CustomRoomBackgroundActivity.h;
                    RoomSelectBackgroundDialog roomSelectBackgroundDialog = this.a;
                    Context contextRequireContext = roomSelectBackgroundDialog.requireContext();
                    contextRequireContext.getClass();
                    e18.R(contextRequireContext, ((Number) roomSelectBackgroundDialog.h.getValue()).longValue());
                }
            });
        } else {
            Intrinsics.h("binding");
            throw null;
        }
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
            window.setLayout(-1, -2);
        }
    }
}