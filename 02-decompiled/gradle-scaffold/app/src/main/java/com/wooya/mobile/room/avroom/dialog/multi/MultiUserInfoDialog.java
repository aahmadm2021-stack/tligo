package com.wooya.mobile.room.avroom.dialog.multi;

import com.wooya.mobile.R;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.databinding.DataBinderMapperImpl;
import com.tongdaxing.erban.libcommon.glide.a;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack;
import com.tongdaxing.erban.libcommon.widget.image.RecycledImageView;
import com.tongdaxing.xchat_core.UriProvider;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_core.bean.IMChatRoomMember;
import com.tongdaxing.xchat_core.bean.RoomMicInfo;
import com.tongdaxing.xchat_core.bean.RoomQueueInfo;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.tongdaxing.xchat_core.ext.WeakReferenceDelegate;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.room.bean.RoomInfo;
import com.tongdaxing.xchat_framework.util.util.SingleToastUtil;
import com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment;
import com.wooya.mobile.room.avroom.dialog.multi.MultiUserInfoDialog;
import com.wooya.mobile.ui.me.presenter.MinePresenter;
import defpackage.ht8;
import defpackage.it8;
import defpackage.m47;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;

@ev2(MinePresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Host vs Audience
 * Detected Roles: Other User / Visitor View, Host / Room Owner vs Audience
 * Other-User / Visitor Signals: targetUid
 * Domain Role Signals: isRoomOwner
 * Key Role Branches:
 *   - L317 [Host / Master / Slave]: if (AvRoomDataManager.get().isRoomOwner() && this.f) {
 */
public final class MultiUserInfoDialog extends BaseMvpStatusDialogFragment<c66, MinePresenter> implements c66 {
    public IMChatRoomMember b;
    public m47 d;
    public boolean e;
    public boolean f;
    public static final /* synthetic */ kx6[] h = {new MutablePropertyReference1Impl(MultiUserInfoDialog.class, "_delegate", "get_delegate()Lcom/wooya/mobile/room/avroom/dialog/multi/MultiUserInfoDialogDelegate;", 0)};
    public static final vu4 g = new vu4(27);
    public int a = -2;
    public final WeakReferenceDelegate c = new WeakReferenceDelegate();

    public final void F4() {
        dismiss();
    }

    public final it8 S6() {
        return (it8) this.c.getValue(this, h[0]);
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final void initArguments(Bundle bundle) {
        bundle.getClass();
        this.b = bundle.getParcelable("CHAT_MEMBER_INFO");
        this.a = bundle.getInt("MEMBER_MICRO_POS", -2);
        this.e = bundle.getBoolean("HIDE_GIFT", false);
        this.f = bundle.getBoolean("showMainSet", false);
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final void initView(View view, Bundle bundle) {
        view.getClass();
        if (this.e) {
            m47 m47Var = this.d;
            if (m47Var == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            CommonViewExtKt.setGone(m47Var.c);
            m47 m47Var2 = this.d;
            if (m47Var2 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            CommonViewExtKt.setGone(m47Var2.h);
        }
        if (this.f) {
            return;
        }
        m47 m47Var3 = this.d;
        if (m47Var3 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        CommonViewExtKt.setGone(m47Var3.e);
        m47 m47Var4 = this.d;
        if (m47Var4 != null) {
            CommonViewExtKt.setGone(m47Var4.i);
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final View onBindView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        int i = m47.l;
        DataBinderMapperImpl dataBinderMapperImpl = r23.a;
        m47 m47Var = (m47) hbe.inflateInternal(layoutInflater, R.layout.layout_dialog_multi_user_info, viewGroup, false, (Object) null);
        m47Var.getClass();
        this.d = m47Var;
        View root = m47Var.getRoot();
        root.getClass();
        return root;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final void onLoadData() {
        IMChatRoomMember iMChatRoomMember = this.b;
        if (iMChatRoomMember == null) {
            dismiss();
            return;
        }
        m47 m47Var = this.d;
        if (m47Var == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        m47Var.k.setText(iMChatRoomMember.getNick());
        m47 m47Var2 = this.d;
        if (m47Var2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        a.g(m47Var2.b, iMChatRoomMember.getAvatar(), false, 0, 6);
        RoomQueueInfo roomQueueMemberInfoByAccount = AvRoomDataManager.get().getRoomQueueMemberInfoByAccount(iMChatRoomMember.getAccount());
        if (roomQueueMemberInfoByAccount != null) {
            if (roomQueueMemberInfoByAccount.mRoomMicInfo == null || roomQueueMemberInfoByAccount.mChatRoomMember == null) {
                roomQueueMemberInfoByAccount = null;
            }
            if (roomQueueMemberInfoByAccount != null) {
                RoomMicInfo roomMicInfo = roomQueueMemberInfoByAccount.mRoomMicInfo;
                m47 m47Var3 = this.d;
                if (m47Var3 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                m47Var3.f.setImageResource(roomMicInfo.isMicMute() ? R.mipmap.icon_room_sound_off_old : R.mipmap.icon_room_sound_on_old);
                m47 m47Var4 = this.d;
                if (m47Var4 != null) {
                    m47Var4.j.setText(getString(roomMicInfo.isMicMute() ? R.string.no_forbid_mic : R.string.forbid_mic));
                    return;
                } else {
                    Intrinsics.h("_binding");
                    throw null;
                }
            }
        }
        dismiss();
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final int setContentLayout() {
        return R.layout.layout_dialog_multi_user_info;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final int setGravity() {
        return 80;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final void setOnClickListener() {
        m47 m47Var = this.d;
        if (m47Var == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        int i = 0;
        m47Var.b.setOnClickListener(new ht8(this, i));
        m47 m47Var2 = this.d;
        if (m47Var2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        m47Var2.f.setOnClickListener(new ht8(this, 1));
        m47 m47Var3 = this.d;
        if (m47Var3 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        m47Var3.d.setOnClickListener(new ht8(this, 2));
        m47 m47Var4 = this.d;
        if (m47Var4 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        m47Var4.c.setOnClickListener(new ht8(this, 3));
        m47 m47Var5 = this.d;
        if (m47Var5 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        m47Var5.a.setOnClickListener(new View.OnClickListener() { // from class: et8
            public final void onClick(View view) {
                vu4 vu4Var = MultiUserInfoDialog.g;
                this.a.dismiss();
            }
        });
        m47 m47Var6 = this.d;
        if (m47Var6 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        m47Var6.g.setOnClickListener(new View.OnClickListener() { // from class: ft8
            public final void onClick(View view) {
                it8 it8VarS6;
                MultiUserInfoDialog multiUserInfoDialog = this.a;
                IMChatRoomMember iMChatRoomMember = multiUserInfoDialog.b;
                if (iMChatRoomMember != null && (it8VarS6 = multiUserInfoDialog.S6()) != null) {
                    it8VarS6.s1(iMChatRoomMember);
                }
                multiUserInfoDialog.dismiss();
            }
        });
        m47 m47Var7 = this.d;
        if (m47Var7 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        RecycledImageView recycledImageView = m47Var7.g;
        IMChatRoomMember iMChatRoomMember = this.b;
        if (iMChatRoomMember != null && iMChatRoomMember.getLongAccount() == fo2.c(IAuthCore.class).getCurrentUid()) {
            i = 1;
        }
        CommonViewExtKt.visible(recycledImageView, i ^ 1);
        m47 m47Var8 = this.d;
        if (m47Var8 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        m47Var8.e.setOnClickListener(new View.OnClickListener() { // from class: gt8
            public final void onClick(View view) {
                vu4 vu4Var = MultiUserInfoDialog.g;
                MultiUserInfoDialog multiUserInfoDialog = this.a;
                jm3 dialogManager = multiUserInfoDialog.getDialogManager();
                if (dialogManager != null) {
                    dialogManager.p();
                }
                RoomInfo currentRoomInfo = AvRoomDataManager.get().getCurrentRoomInfo();
                long roomId = currentRoomInfo != null ? currentRoomInfo.getRoomId() : 0L;
                IMChatRoomMember iMChatRoomMember2 = multiUserInfoDialog.b;
                if (iMChatRoomMember2 != null) {
                    if (AvRoomDataManager.get().getMainAareUid() == iMChatRoomMember2.getLongAccount()) {
                        final MinePresenter mvpPresenter = multiUserInfoDialog.getMvpPresenter();
                        if (mvpPresenter != null) {
                            com.wooya.mobile.room.model.a aVar = mvpPresenter.c;
                            if (aVar == null) {
                                aVar = new com.wooya.mobile.room.model.a();
                                mvpPresenter.c = aVar;
                            }
                            HttpRequestCallBack<Object> httpRequestCallBack = new HttpRequestCallBack<Object>() { // from class: com.wooya.mobile.ui.me.presenter.MinePresenter$setMultiVideoMainArea$1
                                public final void onFailure(int i2, String str) {
                                    SingleToastUtil.showToast(str);
                                }

                                public final void onSuccess(String str, Object obj) {
                                    MinePresenter minePresenter = mvpPresenter;
                                    if (((t3) minePresenter).mMvpView != null) {
                                        c66 c66Var = ((t3) minePresenter).mMvpView;
                                        c66Var.getClass();
                                        c66Var.dismissDialog();
                                        c66 c66Var2 = ((t3) minePresenter).mMvpView;
                                        c66Var2.getClass();
                                        c66Var2.F4();
                                    }
                                    SingleToastUtil.showToast(R.string.save_success);
                                }
                            };
                            Map defaultParams = aVar.getDefaultParams();
                            defaultParams.put("roomId", String.valueOf(roomId));
                            defaultParams.put("targetUid", String.valueOf(0L));
                            aVar.postRequest(UriProvider.roomConfigAreaSet(), defaultParams, httpRequestCallBack);
                            return;
                        }
                        return;
                    }
                    final MinePresenter mvpPresenter2 = multiUserInfoDialog.getMvpPresenter();
                    if (mvpPresenter2 != null) {
                        long longAccount = iMChatRoomMember2.getLongAccount();
                        com.wooya.mobile.room.model.a aVar2 = mvpPresenter2.c;
                        if (aVar2 == null) {
                            aVar2 = new com.wooya.mobile.room.model.a();
                            mvpPresenter2.c = aVar2;
                        }
                        HttpRequestCallBack<Object> httpRequestCallBack2 = new HttpRequestCallBack<Object>() { // from class: com.wooya.mobile.ui.me.presenter.MinePresenter$setMultiVideoMainArea$1
                            public final void onFailure(int i2, String str) {
                                SingleToastUtil.showToast(str);
                            }

                            public final void onSuccess(String str, Object obj) {
                                MinePresenter minePresenter = mvpPresenter2;
                                if (((t3) minePresenter).mMvpView != null) {
                                    c66 c66Var = ((t3) minePresenter).mMvpView;
                                    c66Var.getClass();
                                    c66Var.dismissDialog();
                                    c66 c66Var2 = ((t3) minePresenter).mMvpView;
                                    c66Var2.getClass();
                                    c66Var2.F4();
                                }
                                SingleToastUtil.showToast(R.string.save_success);
                            }
                        };
                        Map defaultParams2 = aVar2.getDefaultParams();
                        defaultParams2.put("roomId", String.valueOf(roomId));
                        defaultParams2.put("targetUid", String.valueOf(longAccount));
                        aVar2.postRequest(UriProvider.roomConfigAreaSet(), defaultParams2, httpRequestCallBack2);
                    }
                }
            }
        });
        if (AvRoomDataManager.get().isRoomOwner() && this.f) { // [ROLE: Host / Master / Slave]
            m47 m47Var9 = this.d;
            if (m47Var9 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            CommonViewExtKt.setVisible(m47Var9.e);
            m47 m47Var10 = this.d;
            if (m47Var10 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            CommonViewExtKt.setVisible(m47Var10.i);
            IMChatRoomMember iMChatRoomMember2 = this.b;
            if (iMChatRoomMember2 == null || AvRoomDataManager.get().getMainAareUid() != iMChatRoomMember2.getLongAccount()) {
                return;
            }
            m47 m47Var11 = this.d;
            if (m47Var11 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            m47Var11.e.setImageResource(R.mipmap.ic_room_multi_main2_old);
            m47 m47Var12 = this.d;
            if (m47Var12 != null) {
                m47Var12.i.setText(R.string.video_cancel_main);
            } else {
                Intrinsics.h("_binding");
                throw null;
            }
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final boolean setOnTouchOutSideCancel() {
        return true;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final void setWindowLayout(Window window) {
        if (window != null) {
            window.getAttributes().dimAmount = 0.0f;
            window.setLayout(-1, -2);
        }
    }
}